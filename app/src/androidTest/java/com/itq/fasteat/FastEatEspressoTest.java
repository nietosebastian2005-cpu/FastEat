package com.itq.fasteat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.Manifest;
import android.app.Activity;
import android.app.Instrumentation;
import android.widget.Button;
import android.widget.TextView;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.rule.GrantPermissionRule;

import com.itq.fasteat.ui.LoginActivity;
import com.itq.fasteat.ui.MainActivity;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class FastEatEspressoTest {

    @Rule
    public GrantPermissionRule permissionRule =
            GrantPermissionRule.grant(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            );

    @Test
    public void flujoLoginDemoEstudiante() {
        Instrumentation instrumentation = InstrumentationRegistry.getInstrumentation();
        Instrumentation.ActivityMonitor monitor =
                instrumentation.addMonitor(MainActivity.class.getName(), null, false);

        try (ActivityScenario<LoginActivity> scenario = ActivityScenario.launch(LoginActivity.class)) {
            scenario.onActivity(activity -> {
                Button btnDemoEstudiante = activity.findViewById(R.id.btnDemoEstudiante);
                Button btnLogin = activity.findViewById(R.id.btnLogin);

                assertNotNull(btnDemoEstudiante);
                assertNotNull(btnLogin);

                btnDemoEstudiante.performClick();
                if (monitor.getHits() == 0) {
                    btnLogin.performClick();
                }
            });

            Activity mainActivity = instrumentation.waitForMonitorWithTimeout(monitor, 15000);
            assertNotNull(mainActivity);

            instrumentation.runOnMainSync(() -> {
                TextView tvRolTitulo = mainActivity.findViewById(R.id.tvRolTitulo);
                assertNotNull(tvRolTitulo);
                assertEquals("FastEat - Menú Digital", tvRolTitulo.getText().toString());
            });

            mainActivity.finish();
        } finally {
            instrumentation.removeMonitor(monitor);
        }
    }
}