/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.UmemploymentInsureDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UmemploymentInsureEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(UmemploymentInsureDTO dto) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 31 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 32 */     eventDto.setAaz002(dto.getAaz002());
/* 33 */     List<AB02DTO> ab02Lst = dto.getList2Data();
/* 34 */     for (int i = 0; i < dto.getList2Data().size(); i++) {
/*    */       
/* 36 */       eventDto.setAaz309("AC21");
/* 37 */       Long aaz308 = null;
/*    */       try {
/* 39 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 40 */       } catch (Exception e) {
/* 41 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */       } 
/* 43 */       Ac21 ac21 = new Ac21();
/* 44 */       ac21.setAac033(dto.getAae035());
/* 45 */       ac21.setAic001(Long.valueOf(0L));
/* 46 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 47 */       ac21.setAaz159(aaz159);
/* 48 */       ac21.setAaz308(aaz308);
/* 49 */       ac21.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/* 50 */       ac21.setAac001(dto.getAac001());
/* 51 */       ac21.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/* 52 */       ac21.setAac050("03");
/* 53 */       ac21.setAae030(dto.getAae035());
/* 54 */       ac21.setAab050(dto.getAae035());
/* 55 */       ac21.setEac086(((AB02DTO)ab02Lst.get(i)).getEac086());
/* 56 */       ac21.setAae036(HBUtil.getSysdate());
/* 57 */       ac21.setAae011(name);
/* 58 */       sess.save(ac21);
/*    */ 
/*    */ 
/*    */       
/* 62 */       eventDto.setAaz309("AC22");
/* 63 */       Long aaz308_ac22 = null;
/*    */       try {
/* 65 */         aaz308_ac22 = 
/* 66 */           BusinessLogBS.initializeBusEvent(eventDto);
/* 67 */       } catch (Exception e) {
/* 68 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */       } 
/* 70 */       Ac22 ac22 = new Ac22();
/* 71 */       ac22.setAaz308(aaz308_ac22);
/* 72 */       ac22.setAaz159(aaz159);
/* 73 */       ac22.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/* 74 */       ac22.setAaz001(Long.valueOf(dto.getAaz001_1()));
/* 75 */       ac22.setAac001(dto.getAac001());
/* 76 */       ac22.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/* 77 */       ac22.setEzd001(((AB02DTO)ab02Lst.get(i)).getEzd001());
/* 78 */       ac22.setAac050("03");
/* 79 */       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(i)).getAaz289()));
/* 80 */       ac22.setAab033("0");
/* 81 */       ac22.setAae030(dto.getAae035());
/* 82 */       ac22.setAic020(Double.valueOf(0.0D));
/* 83 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 84 */       ac22.setAae036(HBUtil.getSysdate());
/* 85 */       ac22.setAae011(name);
/* 86 */       sess.save(ac22);
/*    */     } 
/* 88 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\UmemploymentInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
