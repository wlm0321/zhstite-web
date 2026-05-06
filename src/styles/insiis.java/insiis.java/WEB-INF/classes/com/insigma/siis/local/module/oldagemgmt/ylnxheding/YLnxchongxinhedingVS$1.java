/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.ylnxheding;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.module.oldagemgmt.ylnxheding.YLnxDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.ylnxheding.YLnxchongxinhedingVS;
/*     */ import java.util.List;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 146 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 147 */     YLnxDTO dto = (YLnxDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), YLnxDTO.class);
/*     */     
/* 149 */     HBSession sess = HBUtil.getHBSession();
/* 150 */     List<Ac10> ac10List = sess.createQuery("from Ac10 where aac001='" + dto.getAac001() + "' and aac155='EKC002'").list();
/* 151 */     if (ac10List.size() > 0) {
/* 152 */       Ac10 ac10 = new Ac10();
/* 153 */       Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 154 */       ac10.setAac001(Long.valueOf(Long.parseLong(dto.getAac001().toString())));
/* 155 */       ac10.setAac155("EKC002");
/* 156 */       ac10.setAac156(dto.getEac004());
/* 157 */       ac10.setAaz305(aaz305);
/* 158 */       sess.save(ac10);
/*     */     } else {
/* 160 */       throw new AppException("璇ヤ汉鍛樻湭浜х敓鍖讳繚骞撮檺锛岃鍏堝仛鍦ㄨ亴杞€€浼戯紒");
/*     */     } 
/*     */     
/* 163 */     if (Long.parseLong(dto.getEac005()) > 0L) {
/* 164 */       Ac10 ac10 = new Ac10();
/* 165 */       Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 166 */       ac10.setAac001(Long.valueOf(Long.parseLong(dto.getAac001().toString())));
/* 167 */       ac10.setAac155("AIC003");
/* 168 */       ac10.setAac156(dto.getEac005());
/* 169 */       ac10.setAaz305(aaz305);
/* 170 */       sess.save(ac10);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\ylnxheding\YLnxchongxinhedingVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
