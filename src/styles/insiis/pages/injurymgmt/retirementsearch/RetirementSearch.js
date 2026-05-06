var change='0';
function query(){
	change='1';
	var aaa149=document.all.aaa149.value;
	var aae002 = document.all.aae002.value;
	var sql="select a.aac001,c.eac001,f.aab004,c.aac003,c.aae135,(select AAA103 from aa10 where aaa100='ALA040' and AAA102 =a.ala040) ala040,(select AAA103 from aa10 where aaa100='ALC060' and AAA102 =a.alc060) alc060,(select sum(d.aae019) from ac61 d where d.aac001=a.aac001 and d.aaa036 like '30%') aae019,b.eic009,nvl((select sum(e.eia008) from iaa2 e where e.eia003='1001' and e.eia004='5090' and e.aaz308=b.aaz308),0) eia008,b.aae013 from lc01 a,ic09 b,ac01 c,ae10 f,ab01 g where a.aac001=b.aac001 and c.aac001=a.aac001 and f.aaz001=a.aaz001 and a.aaz001=g.aaz001";
	if(document.all.aaz001.value!=null && document.all.aaz001.value!=''){
		sql=sql+" and f.aaz001="+document.all.aaz001.value;
	}
	if(aaa149!=null && aaa149!=''){
		sql=sql+" and g.aaa149='"+aaa149+"'";
	}
	if(aae002!=null && aae002!=''){
		sql=sql+" and b.aae002='"+aae002+"'";
	}
	odin.loadPageGridWithQueryParams("gridKc24",{querySQL:sql,sqlType:"SQL"});
}

function   dorowClick(grid,rowIndex,event){
   var data = grid.store.data;
   var aac001 = data.itemAt(rowIndex).get('aac001');
 	var tabs=top.main.tabs;
	var aid="4028c97d16c1948e0116c20bacc00002"; //模块编码，非子系统编码     
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_CORP&aac001="+aac001+"",false,"");
 }
 function print(){
// 	var benefitListStore = Ext.getCmp("gridKc24").store;
// 	if(benefitListStore.data.length<=0){
// 		alert("请先点击查询");
// 		return;
// 	}
 	if(change=='0'){
 		alert("请先点击查询");
 		return;
 	}
 	odin.billPrint("JX02020001","","temp_data "+document.all.data_temp.value,true);
 	change='0';
 }
 
  function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    }

