/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CheckInsureBS
/*     */   extends BSSupport
/*     */ {
/*     */   public int checkPersonInsure(String aae140, Long aac001, Long aaz001, String eac066, String eac086) throws AppException {
/*  32 */     boolean flag = false;
/*  33 */     int sum = 0;
/*  34 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  35 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  36 */     if (aae140.equalsIgnoreCase("22") && 
/*  37 */       !eac066.equalsIgnoreCase("30")) {
/*  38 */       throw new AppException("濮撳悕锛? + bs.findPersonInfo(aac001).getAac003() + "锛岃韩浠借瘉鍙凤細" + bs.findPersonInfo(aac001).getAae135() + "璇ヤ汉鍛樹笉鏄叕鍔″憳涓嶈兘鍙傚姞鍏姟鍛樿ˉ鍔╋紒");
/*     */     }
/*     */ 
/*     */     
/*  42 */     if (aae140.equalsIgnoreCase("10") || aae140.equalsIgnoreCase("20")) {
/*  43 */       List<Ac25> ac25list = upbs.checkInsuPayFalse(aac001, aae140);
/*  44 */       if (ac25list != null && !ac25list.isEmpty()) {
/*  45 */         throw new AppException("濮撳悕锛? + bs.findPersonInfo(aac001).getAac003() + "锛岃韩浠借瘉鍙凤細" + bs.findPersonInfo(aac001).getAae135() + "璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鍦ㄧ洿绠′腑姝ｅ父缂磋垂锛?);
/*     */       }
/*     */     } 
/*     */     
/*  49 */     List<PersonInsuranceDTO> personlist = bs.getPeopleInsureInfo(aac001);
/*  50 */     PersonInsuranceDTO dto = new PersonInsuranceDTO();
/*  51 */     for (int i = 0; i < personlist.size(); i++) {
/*  52 */       String aae140_person = ((PersonInsuranceDTO)personlist.get(i)).getAae140();
/*  53 */       if (aae140.equals(aae140_person)) {
/*  54 */         dto = personlist.get(i);
/*  55 */         flag = true;
/*     */         break;
/*     */       } 
/*     */     } 
/*  59 */     if (flag) {
/*     */       
/*  61 */       String aac008_person = dto.getAac008();
/*  62 */       String aac031_person = dto.getAac031();
/*     */       
/*  64 */       String eac086_person = dto.getEac086();
/*     */       
/*  66 */       if (aac008_person.equalsIgnoreCase("1") && aac031_person.equalsIgnoreCase("1")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  75 */         sum = 0;
/*     */       }
/*  77 */       else if (aac008_person.equalsIgnoreCase("1") && !aac031_person.equalsIgnoreCase("1")) {
/*  78 */         if (aae140.equalsIgnoreCase("20")) {
/*  79 */           if (eac086_person == null) {
/*  80 */             sum = 3;
/*     */           }
/*  82 */           else if (eac086_person.equals(eac086)) {
/*  83 */             sum = 1;
/*     */           } else {
/*  85 */             sum = 3;
/*     */           } 
/*     */         } else {
/*     */           
/*  89 */           sum = 1;
/*     */         } 
/*  91 */       } else if (!aac008_person.equalsIgnoreCase("1")) {
/*  92 */         sum = 2;
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     return sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkBZDPersonInsure(String aae140, Long aac001, String aaz289, String ezd001) throws AppException {
/* 109 */     int sum = 0;
/* 110 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 111 */     List<PersonInsuranceDTO> personlist = bs.getPeopleInsureInfo(aac001, aae140, aaz289, ezd001);
/* 112 */     if (personlist == null || !personlist.isEmpty()) {
/* 113 */       sum = 2;
/*     */     } else {
/* 115 */       String aac008_person = ((PersonInsuranceDTO)personlist.get(0)).getAac008();
/* 116 */       String aac031_person = ((PersonInsuranceDTO)personlist.get(0)).getAac008();
/* 117 */       if (aac008_person.equals("1") && (aac031_person.equals("1") || aac031_person.equals("2"))) {
/* 118 */         sum = 0;
/* 119 */         PersonPublicDTO dto = bs.findPersonInfo(aac001);
/* 120 */         if (aae140.equals("13"))
/* 121 */           throw new AppException("濮撳悕锛? + dto.getAac003() + "锛岃韩浠借瘉鍙凤細" + dto.getAae135() + "璇ヤ汉鍛樺凡缁忓弬鍔犺寰佸湴鍏昏€侊紒"); 
/* 122 */         if (aae140.equals("12"))
/* 123 */           throw new AppException("濮撳悕锛? + dto.getAac003() + "锛岃韩浠借瘉鍙凤細" + dto.getAae135() + "璇ヤ汉鍛樺凡缁忓弬鍔犲煄涔″眳淇濆吇鑰侊紒"); 
/* 124 */         if (aae140.equals("16")) {
/* 125 */           throw new AppException("濮撳悕锛? + dto.getAac003() + "锛岃韩浠借瘉鍙凤細" + dto.getAae135() + "璇ヤ汉鍛樺凡缁忓弬鍔犲啘濠氱煡闈掑吇鑰侊紒");
/*     */         }
/* 127 */       } else if (aac008_person.equals("1") && !aac031_person.equals("1") && !aac031_person.equals("2")) {
/* 128 */         sum = 1;
/*     */       } else {
/* 130 */         sum = 3;
/*     */       } 
/*     */     } 
/*     */     
/* 134 */     return sum;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkInsure(Long aac001) throws AppException {
/* 146 */     HBSession session = HBUtil.getHBSession();
/* 147 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 order by a.aae140 asc");
/* 148 */     query.setLong("aac001", aac001.longValue());
/* 149 */     List<Ac02> list = query.list();
/* 150 */     boolean flag0 = false;
/* 151 */     if (list == null || list.isEmpty()) {
/* 152 */       flag0 = true;
/*     */     } else {
/* 154 */       int s = 0;
/* 155 */       for (int i = 0; i < list.size(); i++) {
/* 156 */         if ((((Ac02)list.get(i)).getAae140().equals("10") || ((Ac02)list.get(i)).getAae140().equals("20")) && ((Ac02)list.get(i)).getAac008().equals("1")) {
/* 157 */           s = 1;
/*     */           break;
/*     */         } 
/*     */       } 
/* 161 */       if (s == 0) {
/* 162 */         flag0 = true;
/*     */       }
/*     */     } 
/* 165 */     return flag0;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\CheckInsureBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
