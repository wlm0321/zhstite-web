/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ReEmploymentDTO;
/*    */ import com.insigma.siis.local.business.unemployment.entity.Jca8;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ public class ReEmploymentBS
/*    */   extends BSSupport implements IEvent {
/*    */   List<ReEmploymentDTO> list;
/*    */   
/*    */   public List<ReEmploymentDTO> getList() {
/* 20 */     return this.list;
/*    */   }
/*    */   
/*    */   public void setList(List<ReEmploymentDTO> list) {
/* 24 */     this.list = list;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<ReEmploymentDTO> retrivePerson(String aae002) throws AppException {
/* 29 */     List<ReEmploymentDTO> reemploymentDTOLst = new ArrayList<ReEmploymentDTO>();
/* 30 */     String sql = "select a.eac001,a.aac003,b.eae007,b.eae008,a.aac001,c.ejc004,c.ejc001 ,nvl(d.eab036, ' '),d.ajc097,count(f.aae002) ,d.ajc097-count(f.aae002) AJC059, b.aaz001,b.aaz159 from jca4 t,ac01 a , ac60 b ,jc20 c  ,jc10 d ,ac82 f   where t.ejc016 in ('03','04','05','06','07','08','09','10')  and t.aac001=b.aac001 and a.aac001=b.aac001 and b.aac001=c.aac001 and d.aac001=a.aac001 and b.eae003='50' and  f.eae003=50 and f.aac001 = a.aac001 and t.aae002=:aae002  and (f.aae002 between b.eae007 and b.eae008) group by a.eac001,a.aac003,b.eae007,b.eae008,a.aac001,c.ejc004,c.ejc001 ,d.eab036,d.ajc097,b.aaz001,b.aaz159";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 38 */     sQLQuery.setLong("aae002", Long.valueOf(aae002).longValue());
/* 39 */     List<?> list = sQLQuery.list();
/* 40 */     for (int i = 0; i < list.size(); i++) {
/* 41 */       ReEmploymentDTO reemploymentDTO = new ReEmploymentDTO();
/* 42 */       reemploymentDTO.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/* 43 */       reemploymentDTO.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/* 44 */       reemploymentDTO.setEae007(String.valueOf(((Object[])list.get(i))[2]));
/* 45 */       reemploymentDTO.setEae008(String.valueOf(((Object[])list.get(i))[3]));
/* 46 */       reemploymentDTO.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 47 */       reemploymentDTO.setEjc004(String.valueOf(((Object[])list.get(i))[5]));
/* 48 */       reemploymentDTO.setEjc001(String.valueOf(((Object[])list.get(i))[6]));
/* 49 */       reemploymentDTO.setEab036(String.valueOf(((Object[])list.get(i))[7]));
/* 50 */       reemploymentDTO.setAjc097(Long.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/* 51 */       reemploymentDTO.setAjc097_1(Long.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/* 52 */       reemploymentDTO.setAjc059(Long.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/* 53 */       reemploymentDTO.setAaz001(Long.valueOf(String.valueOf(((Object[])list.get(i))[11])));
/* 54 */       reemploymentDTO.setAaz159(Long.valueOf(String.valueOf(((Object[])list.get(i))[12])));
/*    */       
/* 56 */       reemploymentDTOLst.add(reemploymentDTO);
/*    */     } 
/* 58 */     return reemploymentDTOLst;
/*    */   }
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
/* 72 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 74 */     for (int i = 0; i < this.list.size(); i++) {
/* 75 */       ReEmploymentDTO dto = this.list.get(i);
/* 76 */       Jca8 jca8 = new Jca8();
/* 77 */       BeanUtil.propertyCopy(dto, jca8);
/* 78 */       sess.save(jca8);
/*    */     } 
/* 80 */     sess.flush();
/* 81 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\ReEmploymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
