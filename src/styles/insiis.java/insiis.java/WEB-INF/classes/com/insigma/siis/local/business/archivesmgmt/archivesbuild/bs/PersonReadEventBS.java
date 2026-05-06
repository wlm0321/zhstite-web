/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonReadEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(AddRegVSDTO dto) throws AppException {
/*  33 */     InsuranceRelation insurance = new InsuranceRelation();
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  36 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  37 */     eventDto.setAaz002(dto.getAaz002());
/*  38 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*  39 */     List<AB02DTO> ab02Lst = dto.getAb02List();
/*  40 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  41 */     for (int i = 0; i < ab02Lst.size(); i++) {
/*  42 */       Ac02DTO ac02dto = new Ac02DTO();
/*  43 */       ac02dto.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/*  44 */       ac02dto.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  45 */       ac02dto.setAac001(dto.getAac001());
/*  46 */       ac02dto.setEac086(((AB02DTO)ab02Lst.get(i)).getEac086());
/*  47 */       list.add(ac02dto);
/*  48 */       relationdto.setAc02(list);
/*     */       
/*  50 */       eventDto.setAaz309("AC21");
/*  51 */       Long aaz308 = null;
/*     */       try {
/*  53 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  54 */       } catch (Exception e) {
/*  55 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  57 */       Ac21 ac21 = new Ac21();
/*  58 */       ac21.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  59 */       ac21.setAac001(dto.getAac001());
/*  60 */       ac21.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/*  61 */       ac21.setAac050(dto.getAac050());
/*  62 */       ac21.setAae030(dto.getAab050());
/*  63 */       ac21.setAab050(dto.getAab050());
/*  64 */       ac21.setAac033(dto.getAac033());
/*  65 */       ac21.setAic001(Long.valueOf(0L));
/*  66 */       ac21.setEac086(((AB02DTO)ab02Lst.get(i)).getEac086());
/*  67 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  68 */       ac21.setAaz159(aaz159);
/*  69 */       ac21.setAaz308(aaz308);
/*  70 */       ac21.setAae036(HBUtil.getSysdate());
/*  71 */       ac21.setAae011(name);
/*  72 */       if (Long.valueOf(dto.getAae030().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  73 */         throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */       }
/*  75 */       ac21.setEac070("0");
/*  76 */       sess.save(ac21);
/*     */ 
/*     */ 
/*     */       
/*  80 */       eventDto.setAaz309("AC22");
/*  81 */       Long aaz308_ac22 = null;
/*     */       try {
/*  83 */         aaz308_ac22 = 
/*  84 */           BusinessLogBS.initializeBusEvent(eventDto);
/*  85 */       } catch (Exception e) {
/*  86 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  88 */       Ac22 ac22 = new Ac22();
/*  89 */       ac22.setAaa027(((AB02DTO)ab02Lst.get(i)).getAaa027());
/*  90 */       ac22.setAaz001(dto.getAaz001());
/*  91 */       ac22.setAac001(dto.getAac001());
/*  92 */       ac22.setAae140(((AB02DTO)ab02Lst.get(i)).getAae140());
/*  93 */       ac22.setEzd001(((AB02DTO)ab02Lst.get(i)).getEzd001());
/*  94 */       ac22.setEac066(dto.getEac066());
/*  95 */       ac22.setAac050(dto.getAac050());
/*  96 */       ac22.setAac013(((AB02DTO)ab02Lst.get(i)).getAac013());
/*  97 */       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(i)).getAaz289()));
/*  98 */       ac22.setAab033(((AB02DTO)ab02Lst.get(i)).getAab033());
/*  99 */       ac22.setAae030(dto.getAae030());
/* 100 */       ac22.setAic020(Double.valueOf(0.0D));
/* 101 */       ac22.setAaz308(aaz308_ac22);
/* 102 */       ac22.setAaz159(aaz159);
/* 103 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 104 */       ac22.setAae036(HBUtil.getSysdate());
/* 105 */       ac22.setAae011(name);
/* 106 */       sess.save(ac22);
/*     */     } 
/* 108 */     insurance.Relation(relationdto, dto.getEac066());
/* 109 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonReadEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
