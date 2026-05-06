/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.SysdateParammgmtDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ea04;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class SysdateParammgmtEventBS {
/*    */   List<SysdateParammgmtDTO> ea04ParamLst;
/*    */   
/*    */   public List<String> getDelLst() {
/* 17 */     return this.delLst;
/*    */   } List<String> delLst;
/*    */   public void setDelLst(List<String> delLst) {
/* 20 */     this.delLst = delLst;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<SysdateParammgmtDTO> getEa04ParamLst() {
/* 25 */     return this.ea04ParamLst;
/*    */   }
/*    */   public void setEa04ParamLst(List<SysdateParammgmtDTO> ea04ParamLst) {
/* 28 */     this.ea04ParamLst = ea04ParamLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<SysdateParammgmtDTO> retriveSysdateParam(Long nd) throws AppException {
/* 37 */     List<SysdateParammgmtDTO> ea04Lst = new ArrayList<SysdateParammgmtDTO>();
/* 38 */     String newNd = String.valueOf(String.valueOf(nd)) + "%";
/* 39 */     Query query = HBUtil.getHBSession().createQuery("from Ea04 t where t.aae002 like :nd order by t.aae002");
/* 40 */     query.setString("nd", newNd);
/* 41 */     List<Ea04> ea04Data = query.list();
/* 42 */     for (int i = 0; i < ea04Data.size(); i++) {
/* 43 */       SysdateParammgmtDTO sysdateParammgmtDTO = new SysdateParammgmtDTO();
/* 44 */       BeanUtil.propertyCopy(ea04Data.get(i), sysdateParammgmtDTO);
/* 45 */       ea04Lst.add(sysdateParammgmtDTO);
/*    */     } 
/* 47 */     return ea04Lst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 62 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 64 */     for (int i = 0; i < this.ea04ParamLst.size(); i++) {
/* 65 */       if (((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getFlag().longValue() == 0L) {
/* 66 */         Ea04 ea04 = new Ea04();
/*    */         
/* 68 */         ea04.setAae002(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getAae002());
/* 69 */         ea04.setEaz062(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz062());
/* 70 */         ea04.setEaz063(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz063());
/* 71 */         ea04.setEaz064(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz064());
/* 72 */         ea04.setEaz065(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz065());
/* 73 */         ea04.setEaz066(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz066());
/* 74 */         ea04.setEaz067(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz067());
/* 75 */         sess.save(ea04);
/*    */       } 
/*    */ 
/*    */       
/* 79 */       if (((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getFlag().longValue() == 2L) {
/* 80 */         Ea04 ea04 = (Ea04)sess.load(Ea04.class, ((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getAae002());
/* 81 */         ea04.setEaz062(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz062());
/* 82 */         ea04.setEaz063(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz063());
/* 83 */         ea04.setEaz064(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz064());
/* 84 */         ea04.setEaz065(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz065());
/* 85 */         ea04.setEaz066(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz066());
/* 86 */         ea04.setEaz067(((SysdateParammgmtDTO)this.ea04ParamLst.get(i)).getEaz067());
/* 87 */         sess.update(ea04);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 92 */     if (this.delLst.size() > 0) {
/* 93 */       for (int m = 0; m < this.delLst.size(); m++) {
/* 94 */         Ea04 ea04 = (Ea04)sess.load(Ea04.class, Long.valueOf(this.delLst.get(m)));
/* 95 */         sess.delete(ea04);
/*    */       } 
/*    */     }
/* 98 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\SysdateParammgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
