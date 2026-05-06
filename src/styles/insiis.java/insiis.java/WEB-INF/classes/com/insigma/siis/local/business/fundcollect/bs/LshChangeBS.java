/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.Db04DTO;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Db04;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LshChangeBS
/*    */ {
/*    */   private Db04DTO ob04ForChangeDTO;
/*    */   
/*    */   public Db04DTO getOb04ForChangeDTO() {
/* 24 */     return this.ob04ForChangeDTO;
/*    */   }
/*    */   public void setOb04ForChangeDTO(Db04DTO ob04ForChangeDTO) {
/* 27 */     this.ob04ForChangeDTO = ob04ForChangeDTO;
/*    */   }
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
/*    */   public List<Db04DTO> getDb04Info(String eab001, String aae140, Long aae002) throws AppException {
/* 40 */     List<Db04DTO> list = new ArrayList<Db04DTO>();
/* 41 */     String sql = "select a.id,a.ywlsh,a.dsqybm,decode(a.jjxlbm,'2940100','浼佷笟鍏昏€佸崟浣嶇即','2940200','浼佷笟鍏昏€佷釜浜虹即','2940101','鏈哄叧鍏昏€佸崟浣嶇即','2940201','鏈哄叧鍏昏€佷釜浜虹即','2830100','鍩烘湰鍖荤枟鍗曚綅缂?,'2830200','鍩烘湰鍖荤枟涓汉缂?,'2850100','宸ヤ激鍗曚綅缂?,'2850200','宸ヤ激涓汉缂?,'2860100','鐢熻偛鍗曚綅缂?,'2860200','鐢熻偛涓汉缂?,'2840100','澶变笟鍗曚綅缂?,'2840200','澶变笟涓汉缂?,'2830600','鍏姟鍛樿ˉ鍔?,'2830800','鍩庨晣鑱屽伐琛ュ姪') as aae140,a.qsny||lpad(a.jsny,2,0) as aae002, a.yzje,decode(a.flag,'0','涓氬姟鏈埌甯?,'1','涓氬姟宸插埌甯?,'2','涓氬姟鍒板笎澶辫触') as flag from db04 a where  (a.dsqybm='" + 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 46 */       eab001 + "') and ((a.qsny||lpad(a.jsny,2,0))=" + aae002 + ") and (SBp_Public.f_Isbeingintersection(decode('" + aae140 + "','10','2940100,2940200','11','2940101,2940201','20','2830100,2830200','30','2850100,2850200','40','2860100,2860200','50','2840100,2840200','22','2830600','23','2830800'),a.jjxlbm,',') = 1) and a.ywlsh=0 and a.lx='0' ";
/* 47 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 48 */     for (int i = 0; i < hpLst.size(); i++) {
/* 49 */       HashMap hp = hpLst.get(i);
/* 50 */       Db04DTO dto = new Db04DTO();
/* 51 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/* 52 */       list.add(dto);
/*    */     } 
/* 54 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save() throws AppException {
/* 62 */     HBSession session = HBUtil.getHBSession();
/* 63 */     Query db04Query = session.createQuery("from Db04 a where a.id=:id");
/* 64 */     db04Query.setLong("id", this.ob04ForChangeDTO.getId().longValue());
/* 65 */     List<Db04> db04List = db04Query.list();
/* 66 */     if (db04List.size() > 0) {
/* 67 */       Db04 db04 = db04List.get(0);
/* 68 */       db04.setYwlsh(this.ob04ForChangeDTO.getYwlsh());
/* 69 */       session.update(db04);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\LshChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
