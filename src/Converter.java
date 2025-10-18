public class Converter {
    double rateUSD;
    double rateEUR;
    double rateCNY;

    Converter(double rateUSD, double rateEUR, double rateCNY) {
        this.rateUSD = rateUSD;
        this.rateEUR = rateEUR;
        this.rateCNY = rateCNY;
    }

    void convert(double rubles, int currency) {
        if(currency == 1){
            System.out.println("Ваши сбережения в долларах: " + rubles / rateUSD);
        } else if(currency == 2){
            System.out.println("Ваши сбережения в евро: " + rubles / rateEUR);
        } else if(currency == 3){
            System.out.println("Ваши сбережения в юанях: " + rubles / rateCNY);
        } else {
            System.out.println("Введена неизвестная валюта");
        }
    }
}
