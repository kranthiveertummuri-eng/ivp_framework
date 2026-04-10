package db.objects;

import db.models.VwRefWhodrugMpDetailsModel;
import db.queries.objects.VwRefWhodrugMpDetailsQueries;

public enum WhoDrugSnowflake {
    //Product Name + MEDICINAL_PROD_ID

    ABBOPLEGISOL_3708398("3708398.UNS.B05XA.001.Medicinal product.Unspecified"),
    ABILIFY_4036736("4036736.DEU.N05AX.101.Medicinal product.10 mg"),
    ACNE_AID_1249211("1249211.CAN.D10AB.001.Medicinal product.Unspecified"),
    ACNE_AID_36807("36807.CAN.D10AB.001.Medicinal product.Unspecified"),
    ADOMEGLIVANT_3237887("3237887.N/A.V98.001.Medicinal product.Unspecified"),
    ALGOGEN_1224901("1224901.THA.N02BE.001.Medicinal product.Unspecified"),
    AMOX_1914594("1914594.USA.J01CA.001.Medicinal product.Unspecified"),
    AMOX_712955("712955.SGP.J01CA.150.Medicinal product.Unspecified"),
    ARDEYBRONCHOL_2291963("2291963.DEU.V90.001.Herbal remedy.Unspecified"),
    ASAWIN_565727("565727.UNS.N02BA.001.Medicinal product.Unspecified"),
    ASPIRIN_DIREKT_84860("84860.UNS.A01AD.001.Medicinal product.Unspecified"),
    ASPIRIN_DIREKT_723971("723971.SVK.N02BA.125.Medicinal product.Unspecified"),
    ASPIRIN_DIREKT_1416352("1416352.SVK.N02BA.001.Medicinal product.Unspecified"),
    ACENOL_1478688("1478688.THA.N02BE.001.Medicinal product.Unspecified"),
    ACELONAC_3032826("3032826.UNS.M01AB.001.Medicinal product.Unspecified"),
    ABESIRA_3485922("3485922.UNS.A13A.001.Medicinal product.Unspecified"),
    ACENOL_135866("135866.UNS.C10AD.001.Medicinal product.Unspecified"),
    ACOVAX_1007522("1007522.THA.J05AB.100.Medicinal product.Unspecified"),
    AMINOHYDROXYBUTERIC_ACID_2775218("2775218.N/A.N03AG.001.Medicinal product.Unspecified"),
    AMOXAPINE_ACID_1324785("1324785.USA.N06AA.001.Medicinal product.Unspecified"),
    BUFOGENIN_268156("268156.N/A.R07AB.001.Medicinal product.Unspecified"),
    CIPROBAY_3520149("3520149.UNS.S02CA.001.Medicinal product.Unspecified"),
    CLOTRIMAZOLE_4029041("4029041.UKR.D01AC.001.Medicinal product.Unspecified"),
    FENAC_510048("510048.UNS.M01AB.001.Medicinal product.Unspecified"),
    WONDER_LEGS_3379935("3379935.DEU.V90.001.Herbal remedy.Unspecified"),
    DEXAMETHASONE_1325694("1325694.USA.S01BA.001.Medicinal product.Unspecified"),
    JENAMAZOL_1471922("1471922.UKR.D01AC.001.Medicinal product.Unspecified"),
    KENDOL_4434526("4434526.CHL.N02BE.127.Medicinal product.665 mg"),
    KETAZON_3984875("3984875.ZMB.J02AB.100.Medicinal product.200 mg"),
    KETAZON_89611("89611.UNS.M01AA.001.Medicinal product.Unspecified"),
    KWIT_19398("19398.CAN.R03BX.001.Medicinal product.Unspecified"),
    ONE_DAY_2868576("2868576.USA.G01AF.478.Medicinal product.Unspecified"),
    ONE_DAY_2868578("2868578.USA.G01AF.001.Medicinal product.Unspecified"),
    PACEMOL_2961587("2961587.THA.N02BE.100.Medicinal product.500 mg"),
    PARACETAMOL_2933351("2933351.THA.N02BE.100.Medicinal product.500 mg"),
    PARACETAMOL_1004195("1004195.THA.N02BE.100.Medicinal product.Unspecified"),
    PARACETAMOL_1001304("1001304.THA.N02BE.100.Medicinal product.Unspecified"),
    PARACETAMOL_1000628("1000628.THA.N02BE.100.Medicinal product.Unspecified"),
    PARACETAMOL_1477712("1477712.THA.N02BE.001.Medicinal product.Unspecified"),
    TRIAZOLAM_1242621("1242621.DNK.N05CD.001.Medicinal product.Unspecified"),
    TRIAZOLAM_1328649("1328649.USA.N05CD.001.Medicinal product.Unspecified"),
    ZUPLENZ("1920215.USA.A04AA.588.Medicinal product.4 mg"),
    JIAN_YANG_4870245("4870245.UNS.G04BE.001.Medicinal product with herbal.Unspecified"),
    SIMPLI_D_4982975("4982975.BRA.A11CC.255.Medicinal product.1000 IU"),
    GRAZAX_4202877("4202877.NLD.V01AW.101.Herbal remedy.75 kIU"),
    COVISHIELD_4792744("4792744.UNS.J07BN.001.Vaccine.Unspecified"),
    HOURS_12_NASAL_3076785("3076785.USA.R01BA.100.Medicinal product.120 mg"),
    DERIVA_C_4442967("4442967.UGA.D10AD.001.Medicinal product.Unspecified"),
    CALQUENCE_4895362("4895362.JPN.L01EL.001.Medicinal product.Unspecified"),
    SWISS_KRISS_1504515("1504515.USA.A06AB.001.Herbal remedy.Unspecified"),
    S_5_METHYLTETRAHYDROFOLATE_2605204("2605204.N/A.B03BB.001.Medicinal product.Unspecified"),
    SOUL_PATTINSON_PARACETAMOL_1044386("1044386.UNS.N02BE.001.Medicinal product.Unspecified"),
    CANESTEN_1470915("1470915.UKR.D01AC.001.Medicinal product.Unspecified"),
    REVLIMID_2250860("2250860.THA.L01XX.001.Medicinal product.Unspecified"),
    PERFORMIX_SST_GLOW_4872278("4872278.USA.A16AX.150.Medicinal product with herbal.Unspecified"),
    ZOTAROLIMUS_1783341("1783341.N/A.L04AH.001.Medicinal product.Unspecified");
    String uniqueId;

    WhoDrugSnowflake(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public VwRefWhodrugMpDetailsModel getProduct() {
        return VwRefWhodrugMpDetailsQueries.getProductByUniqueId(uniqueId);
    }

}
