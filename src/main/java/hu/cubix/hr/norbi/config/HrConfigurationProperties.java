package hu.cubix.hr.norbi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.List;

@ConfigurationProperties(prefix = "hr")
@Component
public class HrConfigurationProperties {

    private Raise raise;

    public Raise getRaise() {
        return raise;
    }

    public void setRaise(Raise raise) {
        this.raise = raise;
    }

    public static class Raise{

        private List<Rule> rules;

        public List<Rule> getRules() {
            return rules;
        }

        public void setRules(List<Rule> rules) {
            this.rules = rules;
        }

        public static class Rule{
            private double minYears;
            private int percent;

            public double getMinYears() {
                return minYears;
            }

            public void setMinYears(double minYears) {
                this.minYears = minYears;
            }

            public int getPercent() {
                return percent;
            }

            public void setPercent(int percent) {
                this.percent = percent;
            }
        }
    }
}
