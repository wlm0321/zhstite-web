/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.zhuanylianxihan;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.zhuanylianxihan.entity.IC04FB;
/*     */ import com.insigma.siis.local.module.accoutmgmt.zhuanylianxihan.ZhuanylLianxihanDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.zhuanylianxihan.ZhuanylLianxihuanVS;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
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
/* 175 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 176 */     ZhuanylLianxihanDTO dto = (ZhuanylLianxihanDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), ZhuanylLianxihanDTO.class);
/* 177 */     dto.setAaz002(aaz002);
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     if (dto.getAaa121().equals("A20023")) {
/* 180 */       dto.setEac075("2");
/* 181 */       Query query = sess.createQuery("from Ic04 a where a.aac079=:aac079 and a.eac075='2' order by a.aaz266 desc");
/* 182 */       query.setString("aac079", dto.getAac079());
/* 183 */       List<Ic04> ic04Lst = query.list();
/* 184 */       if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 185 */         Ic04 ic04 = new Ic04();
/* 186 */         ic04 = ic04Lst.get(0);
/*     */         
/* 188 */         ic04.setAac076(dto.getAac076());
/* 189 */         ic04.setAac077(dto.getAac077());
/* 190 */         ic04.setAac078(dto.getAac078());
/* 191 */         ic04.setAac079(dto.getAac079());
/* 192 */         ic04.setAac080(dto.getAac080());
/* 193 */         ic04.setAae004(dto.getAae004());
/* 194 */         ic04.setEac071(dto.getEac071());
/* 195 */         ic04.setEac073(dto.getEac073());
/* 196 */         ic04.setEac075("2");
/* 197 */         sess.update(ic04);
/*     */       } else {
/* 199 */         Ic04 ic04 = new Ic04();
/* 200 */         ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 201 */         ic04.setAac076(dto.getAac076());
/* 202 */         ic04.setAac077(dto.getAac077());
/* 203 */         ic04.setAac078(dto.getAac078());
/* 204 */         ic04.setAac079(dto.getAac079());
/* 205 */         ic04.setAac080(dto.getAac080());
/* 206 */         ic04.setAae004(dto.getAae004());
/* 207 */         ic04.setEac071(dto.getEac071());
/* 208 */         ic04.setEac073(dto.getEac073());
/* 209 */         ic04.setEac075("2");
/* 210 */         sess.save(ic04);
/*     */       } 
/* 212 */     } else if (dto.getAaa121().equals("A20025")) {
/* 213 */       dto.setEac075("1");
/* 214 */       Query query_ic04 = sess.createQuery("from Ic04 a where a.aac079=" + dto.getAac079() + " and a.eac075 = '1' order by a.aaz266 desc ");
/* 215 */       List<Ic04> ic04Lst = query_ic04.list();
/* 216 */       if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 217 */         Ic04 ic04 = new Ic04();
/* 218 */         ic04 = ic04Lst.get(0);
/*     */         
/* 220 */         ic04.setAac076(dto.getAac076());
/* 221 */         ic04.setAac077(dto.getAac077());
/* 222 */         ic04.setAac078(dto.getAac078());
/* 223 */         ic04.setAac079(dto.getAac079());
/* 224 */         ic04.setAac080(dto.getAac080());
/* 225 */         ic04.setAae004(dto.getAae004());
/* 226 */         ic04.setEac071(dto.getEac071());
/* 227 */         ic04.setEac073(dto.getEac073());
/* 228 */         ic04.setEac075("1");
/* 229 */         sess.update(ic04);
/*     */       } else {
/* 231 */         Ic04 ic04 = new Ic04();
/* 232 */         ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 233 */         ic04.setAac076(dto.getAac076());
/* 234 */         ic04.setAac077(dto.getAac077());
/* 235 */         ic04.setAac078(dto.getAac078());
/* 236 */         ic04.setAac079(dto.getAac079());
/* 237 */         ic04.setAac080(dto.getAac080());
/* 238 */         ic04.setAae004(dto.getAae004());
/* 239 */         ic04.setEac071(dto.getEac071());
/* 240 */         ic04.setEac073(dto.getEac073());
/* 241 */         ic04.setEac075("1");
/* 242 */         sess.save(ic04);
/*     */       } 
/*     */     } 
/* 245 */     sess.flush();
/* 246 */     IC04FB ic04fb = new IC04FB();
/* 247 */     ic04fb.setXh(HBUtil.getSequence("SEQ_XH"));
/* 248 */     ic04fb.setAac001(dto.getAac001());
/* 249 */     ic04fb.setAac079(dto.getAac079());
/* 250 */     ic04fb.setAae036(HBUtil.getSysdate());
/* 251 */     ic04fb.setEac075(dto.getEac075());
/* 252 */     ic04fb.setAaz002(aaz002);
/* 253 */     ic04fb.setAae013(dto.getAae013());
/* 254 */     ic04fb.setAae007(dto.getAae007());
/* 255 */     sess.save(ic04fb);
/* 256 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\zhuanylianxihan\ZhuanylLianxihuanVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
