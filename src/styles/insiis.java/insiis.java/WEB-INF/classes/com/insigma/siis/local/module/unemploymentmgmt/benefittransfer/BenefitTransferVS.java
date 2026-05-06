/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefittransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransferBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTransferDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.TotalMonthsDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitTransferVS
/*     */   extends VSSupport
/*     */ {
/*     */   public TotalMonthsDTO calcTotalMonths(Long aac001) throws AppException {
/*  31 */     return (new BenefitTransferBS()).calcTotalMonth(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitTransferDTO dto) throws AppException {
/*  39 */     String aaa121 = "J10018";
/*  40 */     String bus_Type = "2";
/*  41 */     String aaz309 = "JCA2";
/*  42 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/*  43 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*     */     
/*  45 */     List<BenefitTransferDTO> items = new ArrayList<BenefitTransferDTO>();
/*  46 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/*     */     
/*  48 */     for (int i = 0; i < jList.size(); i++) {
/*  49 */       JSONObject jObj = jList.getJSONObject(i);
/*  50 */       BenefitTransferDTO dto1 = new BenefitTransferDTO();
/*  51 */       dto1.setAaz308(aaz308);
/*  52 */       if (jObj.containsKey("aaz001")) {
/*  53 */         dto1.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*     */       }
/*  55 */       if (jObj.containsKey("aae041")) {
/*  56 */         dto1.setAae041(Long.valueOf(String.valueOf(jObj.getString("aae041").substring(0, 4)) + jObj.getString("aae041").substring(5, 7)));
/*     */       }
/*  58 */       if (jObj.containsKey("aae042")) {
/*  59 */         dto1.setAae042(Long.valueOf(String.valueOf(jObj.getString("aae042").substring(0, 4)) + jObj.getString("aae042").substring(5, 7)));
/*     */       }
/*  61 */       if (jObj.containsKey("ajc092")) {
/*  62 */         dto1.setAjc092(Long.valueOf(jObj.getLong("ajc092")));
/*     */       }
/*  64 */       if (jObj.containsKey("ejc006")) {
/*  65 */         dto1.setEjc006(Long.valueOf(jObj.getLong("ejc006")));
/*     */       }
/*  67 */       items.add(dto1);
/*     */     } 
/*     */     
/*  70 */     SysCal syscal = new SysCal();
/*  71 */     dto.setAaz308(aaz308);
/*  72 */     dto.setAaz002(aaz002);
/*  73 */     dto.setAae002(syscal.getPyym());
/*     */ 
/*     */     
/*  76 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  77 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(dto.getAac001(), "50");
/*     */     
/*  79 */     dto.setAaz159(personelDto.getAaz159());
/*  80 */     dto.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*     */ 
/*     */ 
/*     */     
/*  84 */     dto.setEjc002(new Long(0L));
/*  85 */     dto.setEjc003(new Double(0.0D));
/*  86 */     dto.setEad184(" ");
/*  87 */     dto.setEac170("0");
/*     */     
/*  89 */     BenefitTransferBS bs = new BenefitTransferBS();
/*  90 */     bs.setItems(items);
/*  91 */     bs.setDto(dto);
/*  92 */     bs.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     PrintManager.addBillPrint("JX02010046", "", " aaz002 " + aaz002 + " aae041 " + ((BenefitTransferDTO)items.get(0)).getAae041(), true, 1);
/* 100 */     return aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefittransfer\BenefitTransferVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
