/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.ybzlsl;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.zhuanylianxihan.entity.IC04FB;
/*     */ import com.insigma.siis.local.module.xianshangylzy.ybzlsl.ZhuanylLianxihanDTO;
/*     */ import com.insigma.siis.local.module.xianshangylzy.ybzlsl.ZhuanylLianxihuanVS;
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
/*     */ final class null
/*     */   implements IEventAudit
/*     */ {
/*     */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 159 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 160 */     ZhuanylLianxihanDTO dto = (ZhuanylLianxihanDTO)JSONObject.toBean(JSONObject.fromObject(jsonStr), ZhuanylLianxihanDTO.class);
/* 161 */     dto.setAaz002(aaz002);
/* 162 */     HBSession sess = HBUtil.getHBSession();
/* 163 */     if (dto.getAaa121().equals("A20023")) {
/* 164 */       dto.setEac075("2");
/* 165 */       Query query = sess.createQuery("from Ic04 a where a.aac079=:aac079 and a.eac075='2' order by a.aaz266 desc");
/* 166 */       query.setString("aac079", dto.getAac079());
/* 167 */       List<Ic04> ic04Lst = query.list();
/* 168 */       if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 169 */         Ic04 ic04 = new Ic04();
/* 170 */         ic04 = ic04Lst.get(0);
/*     */         
/* 172 */         ic04.setAac076(dto.getAac076());
/* 173 */         ic04.setAac077(dto.getAac077());
/* 174 */         ic04.setAac078(dto.getAac078());
/* 175 */         ic04.setAac079(dto.getAac079());
/* 176 */         ic04.setAac080(dto.getAac080());
/* 177 */         ic04.setAae004(dto.getAae004());
/* 178 */         ic04.setEac071(dto.getEac071());
/* 179 */         ic04.setEac073(dto.getEac073());
/* 180 */         ic04.setEac075("2");
/* 181 */         sess.update(ic04);
/*     */       } else {
/* 183 */         Ic04 ic04 = new Ic04();
/* 184 */         ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 185 */         ic04.setAac076(dto.getAac076());
/* 186 */         ic04.setAac077(dto.getAac077());
/* 187 */         ic04.setAac078(dto.getAac078());
/* 188 */         ic04.setAac079(dto.getAac079());
/* 189 */         ic04.setAac080(dto.getAac080());
/* 190 */         ic04.setAae004(dto.getAae004());
/* 191 */         ic04.setEac071(dto.getEac071());
/* 192 */         ic04.setEac073(dto.getEac073());
/* 193 */         ic04.setEac075("2");
/* 194 */         sess.save(ic04);
/*     */       } 
/* 196 */     } else if (dto.getAaa121().equals("A20025")) {
/* 197 */       dto.setEac075("1");
/* 198 */       Query query_ic04 = sess.createQuery("from Ic04 a where a.aac079=" + dto.getAac079() + " and a.eac075 = '1' order by a.aaz266 desc ");
/* 199 */       List<Ic04> ic04Lst = query_ic04.list();
/* 200 */       if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 201 */         Ic04 ic04 = new Ic04();
/* 202 */         ic04 = ic04Lst.get(0);
/*     */         
/* 204 */         ic04.setAac076(dto.getAac076());
/* 205 */         ic04.setAac077(dto.getAac077());
/* 206 */         ic04.setAac078(dto.getAac078());
/* 207 */         ic04.setAac079(dto.getAac079());
/* 208 */         ic04.setAac080(dto.getAac080());
/* 209 */         ic04.setAae004(dto.getAae004());
/* 210 */         ic04.setEac071(dto.getEac071());
/* 211 */         ic04.setEac073(dto.getEac073());
/* 212 */         ic04.setEac075("1");
/* 213 */         sess.update(ic04);
/*     */       } else {
/* 215 */         Ic04 ic04 = new Ic04();
/* 216 */         ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 217 */         ic04.setAac076(dto.getAac076());
/* 218 */         ic04.setAac077(dto.getAac077());
/* 219 */         ic04.setAac078(dto.getAac078());
/* 220 */         ic04.setAac079(dto.getAac079());
/* 221 */         ic04.setAac080(dto.getAac080());
/* 222 */         ic04.setAae004(dto.getAae004());
/* 223 */         ic04.setEac071(dto.getEac071());
/* 224 */         ic04.setEac073(dto.getEac073());
/* 225 */         ic04.setEac075("1");
/* 226 */         sess.save(ic04);
/*     */       } 
/*     */     } 
/* 229 */     sess.flush();
/* 230 */     IC04FB ic04fb = new IC04FB();
/* 231 */     ic04fb.setXh(HBUtil.getSequence("SEQ_XH"));
/* 232 */     ic04fb.setAac001(dto.getAac001());
/* 233 */     ic04fb.setAac079(dto.getAac079());
/* 234 */     ic04fb.setAae036(HBUtil.getSysdate());
/* 235 */     ic04fb.setEac075(dto.getEac075());
/* 236 */     ic04fb.setAaz002(aaz002);
/* 237 */     ic04fb.setAae013(dto.getAae013());
/* 238 */     ic04fb.setAae007(dto.getAae007());
/* 239 */     sess.save(ic04fb);
/* 240 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\ybzlsl\ZhuanylLianxihuanVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
