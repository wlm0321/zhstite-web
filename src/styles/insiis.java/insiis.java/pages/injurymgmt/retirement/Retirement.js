var change='0';
function query(){
	var sql="select a.aac001,d.eac001,b.aae004,d.aac003,d.aac004,d.aae135,d.aac006,c.aac008,d.aae013 from ac60 a,ac02 c,ac01 d,ae10 b where a.aac001=c.aac001 and c.aac008='1' and a.aaz001=b.aaz001 and a.eae003='30' and c.aae140='10' and d.aac001=a.aac001 and a.aae116 in ('0','1') and (((select trunc((months_between(trunc(sysdate,'dd'),to_date(d.aac006,'yyyy-mm-dd')))/12) from dual)>=50 and d.aac004='2') or ((select trunc((months_between(trunc(sysdate,'dd'),to_date(d.aac006,'yyyy-mm-dd')))/12) from dual)>=60 and d.aac004='1'))";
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

