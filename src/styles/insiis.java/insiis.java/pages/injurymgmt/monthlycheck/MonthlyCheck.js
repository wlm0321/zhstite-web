var change='0';
function query(){
	change='1';
	var sql="select c.aac001, c.eac001 ,d.aab004, c.aac003 , c.aae135,a.aae010 ,e.txgz ,( select   to_char( add_months(to_date("+document.all.data_temp.value+",'YYYYmm'),1 ),'mm') from dual) data,(select AAA103 from aa10 where aaa100='ALA040' and AAA102 =b.ala040) ala040,b.aae013 from ac60 a,lc01 b,ac01 c,ae10 d,(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='30' and to_char( add_months(to_date("+document.all.data_temp.value+",'YYYYmm'),1 ),'YYYYmm')>=a.aae041 and (to_char( add_months(to_date("+document.all.data_temp.value+",'YYYYmm'),1 ),'YYYYmm')<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) e where  a.aaz001=d.aaz001 and a.aac001=b.aac001 and a.aac001=c.aac001 and a.aac001=e.aac001 and a.eae003='30'";
	odin.loadPageGridWithQueryParams("gridKc24",{querySQL:sql,sqlType:"SQL"});
}

function   dorowClick(grid,rowIndex,event){
   var data = grid.store.data;
   var aac001 = data.itemAt(rowIndex).get('aac001');
   var aae135 = data.itemAt(rowIndex).get('aae135');
 	var tabs=top.main.tabs;
	var aid="4e8f593abf8a1fdc19041e4c80d78cd6"; //模块编码，非子系统编码     
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("4e8f593abf8a1fdc19041e4c80d78cd6","/pages/injurymgmt/allaroundquery/OpenAllAroundQueryAction.do?aac001="+aac001+"",false,"");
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

