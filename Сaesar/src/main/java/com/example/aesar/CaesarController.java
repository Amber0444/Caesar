package com.example.aesar;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static com.example.aesar.Decrypt.Hack;


@Controller
public class CaesarController {

    @GetMapping("/")
    public String index() {
        return "page";
    }

    @PostMapping("/encrypt")
    public String caesar(@RequestParam String plainText,
                         @RequestParam int shift,
                         Model model) {
        String cryptogram = CaesarCipher.cipher(CaesarCipher.cleanText(plainText), shift, true);

        model.addAttribute("encryptedText", cryptogram);
        model.addAttribute("shiftValue", shift);
        model.addAttribute("plainText", plainText);
        return "page";
    }

    @PostMapping("/decrypt")
    public String decryptCaesar(@RequestParam String cryptogram,
                         @RequestParam int shift,
                         Model model) {
        String message = CaesarCipher.cipher(CaesarCipher.cleanText(cryptogram), shift, false);

        model.addAttribute("decryptedText", message);
        model.addAttribute("cryptogram", cryptogram);
        model.addAttribute("decryptShift", shift);
        return "page";
    }

    @PostMapping("/crack")
    public String crackCaesar(@RequestParam String cryptogram,
                                Model model) {

        hackTuple result = Hack(CaesarCipher.cleanText(cryptogram));

        model.addAttribute("crackedText", result.message);
        model.addAttribute("likelyShift", result.mostProbableShift);
        return "page";
    }
}
