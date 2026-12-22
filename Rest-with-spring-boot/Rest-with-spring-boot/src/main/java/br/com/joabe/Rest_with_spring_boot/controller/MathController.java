package br.com.joabe.Rest_with_spring_boot.controller;


import br.com.joabe.Rest_with_spring_boot.exception.UnsupportedMathOperationException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws UnsupportedMathOperationException {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a valid number");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    @RequestMapping("/subtract/{numberOne}/{numberTwo}")
    public Double subtract(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws UnsupportedMathOperationException {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a valid number");
        return convertToDouble(numberOne) - convertToDouble(numberTwo);
    }

    @RequestMapping("multiplication/{numberOne}/{numberTwo}")
    public Double multiplication(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws UnsupportedMathOperationException {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a valid number!");
        return convertToDouble(numberOne) * convertToDouble(numberTwo);
    }

    @RequestMapping("division/{numberOne}/{numberTwo}")
    public Double divison(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws UnsupportedMathOperationException {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo) && notZero(numberTwo)) throw new UnsupportedMathOperationException("Please set a valid number!");
        return convertToDouble(numberOne) / convertToDouble(numberTwo);
    }

    @RequestMapping("average/{numberOne}/{numberTwo}")
    public Double average(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws UnsupportedMathOperationException {
        if (!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedMathOperationException("Please set a valid number!");
        return (convertToDouble(numberOne) + convertToDouble(numberTwo))/2;
    }

    @RequestMapping("root/{number}")
    public Double root(
            @PathVariable("number") String number
    ) throws UnsupportedMathOperationException {
        if(!isNumeric(number)) throw new UnsupportedMathOperationException("Please set a valid number!");
        return Math.sqrt(convertToDouble(number));
    }

    private boolean notZero(String StrNumber) {
        String number  =  StrNumber.replace(",", ".");
        if(number == null || number.isEmpty() || !number.matches("^(?!-?0+(?:\\.0+)?$)-?\\d+(?:\\.\\d+)?$")) return false;
        return true;
    }

    private Double convertToDouble(String StrNumber) throws UnsupportedMathOperationException {
        if(StrNumber == null || StrNumber.isEmpty()) throw new UnsupportedMathOperationException("Please set a valid number");
        String number = StrNumber.replace(",", ".");
        return Double.parseDouble(number);
    }

    private boolean isNumeric(String StrNumber) {
        if(StrNumber == null || StrNumber.isEmpty()) return false;
        String number  =  StrNumber.replace(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
