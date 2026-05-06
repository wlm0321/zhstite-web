function sl(){
var aac147=document.all.aac147.value;
var hskw =document.all.hskw.value;
var lxlx=document.all.lxlx.value;
var aac003=document.all.aac003.value;
sql1="select a.aac001,a.aab301,(select Qmcbname from qmcbcode where qmcbcode='AAC058' and qmcbvalue=a.aac058 and rownum=1) aac058,a.aac147,a.aac003,a.aac004,a.aac005,a.aac006,a.bab004,a.aac009,a.aae006,a.aac060 aav060,b.xxzy,b.lxpch,b.hskwlsh,b.aac001jzbu,b.aac001jz";
sql2=",b.tradedate tradedate1 from Qmcb_LX_BC31 a,Qmcb_LX_LOG b where a.lxpch=b.lxpch";
if(aac147!=null&&aac147!='')
sql2=sql2+" and a.aac147='"+147+"'";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql2=sql2+" and b.hskwlsh is not null";
if(hskw=='0')
sql2=sql2+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedate.value;
if(tradedate!=null&&tradedate!='')
sql2=sql2+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(lxlx!=null&&lxlx!='')
sql2=sql2+" and b.lxlx='"+lxlx+"'";
if(aac003!=null&&aac003!='')
sql2=sql2+" and a.aac003='"+aac003+"'";
querySQL=sql1+sql2;
odin.loadPageGridWithQueryParams("list1",{querySQL:querySQL,sqlType:"SQL"});
}

function sll(){
var aac002=document.all.aac002a.value;
var hskw =document.all.hskwa.value;
var lxlx=document.all.lxlxa.value;
var aac003=document.all.aac003a.value;
sql=" select a.aac002 aac002a,a.aab301 aab301a,a.aac003 aac003a,(select aab004 from Ae10  where aaz001=nvl((select aaz001 from ab01 where aab001=a.aab001),0)) aab004a,a.baz023 baz023a,(select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue=a.aae140) aae140a,a.aac008 aac008a,a.aac031 aac031a,";
sql2="a.baz159 baz159a,b.xxzy xxzya,b.aac001jzbu aac001jzbua,b.hskwlsh hskwlsha,a.lxpch lxpcha,b.aac001jz aac001jza,b.tradedate tradedate2";
sql3=" from Qmcb_LX_BC21 a,qmcb_LX_LOG b where a.lxpch=b.lxpch";
if(aac002!=null&&aac002!='')
sql3=sql3+" and  a.aac002='"+aac002+"'";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql3=sql3+" and b.hskwlsh is not null";
if(hskw=='0')
sql3=sql3+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedatea.value;
if(tradedate!=null&&tradedate!='')
sql3=sql3+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(lxlx!=null&&lxlx!='')
sql3=sql3+" and b.lxlx='"+lxlx+"'";
if(aac003!=null&&aac003!='')
sql3=sql3+" and a.aac003='"+aac003+"'";
querySQL=sql+sql2+sql3;
odin.loadPageGridWithQueryParams("list2",{querySQL:querySQL,sqlType:"SQL"});
}

function slll(){
var aac002=document.all.aac002b.value;
var hskw =document.all.hskwb.value;
var lxlx=document.all.lxlxb.value;
var aac003=document.all.aac003b.value;
sql="select a.aac002 aac002b,a.aab301 aab301b,a.aic161 aic161b,a.aic162 aic162b,(select aab004 from Ae10 where aaz001=nvl((select aaz001 from ab01 where aab001=a.aab001),0)) aab004b,(select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue=a.aae140) aae140b,a.aae116 aae116b,a.eic009 eic009b,";
sql2="b.xxzy xxzyb,b.aac001jzbu aac001jzbub,b.hskwlsh hskwlshb,b.lxpch lxpchb,b.aac001jz aac001jzb,b.tradedate tradedate3";
sql3=" from qmcb_LX_bc22 a,qmcb_lx_log b where a.lxpch=b.lxpch";
if(aac002!=null&&aac002!='')
sql3=sql3+" and  a.aac002='"+aac002+"'";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql3=sql3+" and b.hskwlsh is not null";
if(hskw=='0')
sql3=sql3+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedateb.value;
if(tradedate!=null&&tradedate!='')
sql3=sql3+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(lxlx!=null&&lxlx!='')
sql3=sql3+" and b.lxlx='"+lxlx+"'";
if(aac003!=null&&aac003!='')
sql3=sql3+" and a.aac003='"+aac003+"'";
querySQL=sql+sql2+sql3;
odin.loadPageGridWithQueryParams("list3",{querySQL:querySQL,sqlType:"SQL"});
}
function ssss(){
var tyshxydm=document.all.tyshxydm.value;
var hskw =document.all.hskwb.value;
var lxlx=document.all.lxlxd.value;
sql="select a.tyshxydm,a.dwmc,a.dwclrq,a.dwzczb,a.dwjyfw,a.dwdjjg,a.dwfzrq,a.dwjyzt,a.dwlxrdh,a.dwlxryx,a.dwzxsj,";
sql2="b.xxzy xxzyc,b.aac001jzbu aac001jzbuac,b.hskwlsh hskwlshc,b.lxpch lxpchc,b.aac001jz aac001jzc,b.tradedate tradedate4";
sql3=" from Qmcb_LX_BB02 a,qmcb_lx_log b where a.lxpch=b.lxpch";
if(tyshxydm!=null&&tyshxydm!='')
sql3=sql3+" and tyshxydm='"+tyshxydm+"'";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql3=sql3+" and b.hskwlsh is not null";
if(hskw=='0')
sql3=sql3+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedatec.value;
if(tradedate!=null&&tradedate!='')
sql3=sql3+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(lxlx!=null&&lxlx!='')
sql3=sql3+" and b.lxlx='"+lxlx+"'";
querySQL=sql+sql2+sql3;

odin.loadPageGridWithQueryParams("list4",{querySQL:querySQL,sqlType:"SQL"});
}

function sss(){
var bab010=document.all.bab010e.value;
var aae140 =document.all.aae140e.value;
var lxlx=document.all.lxlxe.value;
var hskw =document.all.hskwe.value;
sql="select a.bab010 bab010e,a.aab301 aab301e,a.aab004 aab004e,(select qmcbname from qmcbcode where QMCBCODE='AAE140' and qmcbvalue=a.aae140) aae140e,a.aab051 aab051e,a.aab050 aab050e,";
sql2="b.xxzy xxzye,b.aac001jzbu aac001jzbuae,b.hskwlsh hskwlshe,b.lxpch lxpche,b.aac001jz aac001jze,b.tradedate tradedate5";
sql3=" from Qmcb_LX_BB01 a,qmcb_lx_log b where a.lxpch=b.lxpch";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql3=sql3+" and b.hskwlsh is not null";
if(hskw=='0')
sql3=sql3+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedatee.value;
if(tradedate!=null&&tradedate!='')
sql3=sql3+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(bab010!=null&&bab010!='')
sql3=sql3+" and a.bab010='"+bab010+"'";
if(aae140!=null&&aae140!='')
sql3=sql3+" and a.aae140='"+aae140+"'";
if(lxlx!=null&&lxlx!='')
sql3=sql3+" and b.lxlx='"+lxlx+"'";
querySQL=sql+sql2+sql3;

odin.loadPageGridWithQueryParams("list5",{querySQL:querySQL,sqlType:"SQL"});
}
function ss(){
var aab001=document.all.aab001f.value;
var aab019=document.all.aab019f.value;
var lxlx=document.all.lxlxe.value;
var hskw =document.all.hskwe.value;
sql="select a.aaz001 aaz001f,a.aab301 aab301f,a.aab004 aab004f,a.aab019 aab019f,a.aab051 aab051f,";
sql2="b.xxzy xxzyf,b.aac001jzbu aac001jzbuaf,b.hskwlsh hskwlshf,b.lxpch lxpchf,b.aac001jz aac001jzf,b.tradedate tradedate6";
sql3=" from Qmcb_LX_aB11 a,qmcb_lx_log b where a.lxpch=b.lxpch";
if(hskw!=null&&hskw!=''){
if(hskw=='1')
sql3=sql3+" and b.hskwlsh is not null";
if(hskw=='0')
sql3=sql3+" and b.hskwlsh is null";
}
var tradedate=document.all.tradedatef.value;
if(tradedate!=null&&tradedate!='')
sql3=sql3+" and b.tradedate between to_date('"+tradedate+" 00:00:00','yyyy-mm-dd hh24:mi:ss') and to_date('"+tradedate+" 23:59:59','yyyy-mm-dd hh24:mi:ss')";
if(aab001!=null&&aab001!='')
sql3=sql3+" and a.aab001='"+aab001+"'";
if(aab019!=null&&aab019!='')
sql3=sql3+" and a.aab019='"+aab019+"'";
if(lxlx!=null&&lxlx!='')
sql3=sql3+" and b.lxlx='"+lxlx+"'";
querySQL=sql+sql2+sql3;

odin.loadPageGridWithQueryParams("list6",{querySQL:querySQL,sqlType:"SQL"});
}

function showwin(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;

//test=grid.store.data.itemAt(rowIndex);
//alert(test);
var aac147=ds.itemAt(rowIndex).get("aac147");
var aac003=ds.itemAt(rowIndex).get("aac003");
//var aac001=ds.itemAt(rowIndex).get("aac001");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbu");
var lxpch=ds.itemAt(rowIndex).get("lxpcha");
var aac001=ds.itemAt(rowIndex).get("aac001jz");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlsh");
var xxzy=ds.itemAt(rowIndex).get("xxzy");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}
function showwin2(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
var aac147=ds.itemAt(rowIndex).get("aac002a");
var aac003=ds.itemAt(rowIndex).get("aac003a");
var aac001=ds.itemAt(rowIndex).get("aac001jza");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbua");
var lxpch=ds.itemAt(rowIndex).get("lxpcha");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlsha");
var xxzy=ds.itemAt(rowIndex).get("xxzya");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}
function showwin3(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
var aac147=ds.itemAt(rowIndex).get("aac002b");
var aac003=ds.itemAt(rowIndex).get("aac003b");
var aac001=ds.itemAt(rowIndex).get("aac001jzb");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbub");
var lxpch=ds.itemAt(rowIndex).get("lxpchb");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlshb");
var xxzy=ds.itemAt(rowIndex).get("xxzyb");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}


function showwin6(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
var aac147=ds.itemAt(rowIndex).get("aaz001f");
var aac003=ds.itemAt(rowIndex).get("aab004f");
var aac001=ds.itemAt(rowIndex).get("aac001jzf");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbuf");
var lxpch=ds.itemAt(rowIndex).get("lxpchf");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlshf");
var xxzy=ds.itemAt(rowIndex).get("xxzyf");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen2.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}
function showwin4(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
var aac147=ds.itemAt(rowIndex).get("tyshxydm");
var aac003=ds.itemAt(rowIndex).get("dwmc");
var aac001=ds.itemAt(rowIndex).get("aac001jzc");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbuc");
var lxpch=ds.itemAt(rowIndex).get("lxpchc");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlshc");
var xxzy=ds.itemAt(rowIndex).get("xxzyc");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen2.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}

function showwin5(grid,rowIndex,event){
var ds=grid.store.data;
	var row= rowIndex;
var aac147=ds.itemAt(rowIndex).get("bab010e");
var aac003=ds.itemAt(rowIndex).get("aab004b");
var aac001=ds.itemAt(rowIndex).get("aac001jze");
var aac001jzbu=ds.itemAt(rowIndex).get("aac001jzbue");
var lxpch=ds.itemAt(rowIndex).get("lxpche");
var hskwlsh=ds.itemAt(rowIndex).get("hskwlshe");
var xxzy=ds.itemAt(rowIndex).get("xxzye");
var test =new Array();
test.push(aac147,aac003,aac001jzbu,lxpch,aac001,hskwlsh,xxzy);
var rs=window.showModalDialog(contextPath+"/pages/Qmcb/lxInfo/winopen2.jsp?aac147="+aac147+"&aac001="+aac001+"&aac003="+aac003+"&aac001jzbu="+aac001jzbu+"&lxpch="+lxpch+"&hskwlsh="+hskwlsh,test,"help:no;status:no;dialogWidth:50;dialogHeight:33");
}

var tab=null;
    function beforeTabChange(tabPanel,newTab,currentTab){
      if(newTab.getId()=="tab1"){
        	tab="tab1";
        	tab1Clicked=true;
        }
	  if(newTab.getId()=="tab2"){
        	tab="tab2";
        	tab2Clicked=true;

        }
       if(newTab.getId()=="tab3"){
        	tab="tab3";
        	tab6Clicked=true;

        }
        if(newTab.getId()=="tab4"){
        	tab="tab4";
        	tab4Clicked=true;
        }
        if(newTab.getId()=="tab5"){
        	tab="tab5";
        	tabClicked=true;
        }
        if(newTab.getId()=="tab6"){
        	tab="tab6";
        	tab6Clicked=true;
        }                      
	}
	/*
function selebb02(){
var tyshxydm=document.all.tyshxydm.value;
var lxlx=document.all.lxlxd.value;
infoBB02(tyshxydm,lxlx,infoBB02aSuss,null)
}
function infoBB02aSuss(response){
	var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list4").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});			
				itemData[i].data.tyshxydm= AlertQueryLst[i].tyshxydm;
				itemData[i].data.dwmc = AlertQueryLst[i].dwmc;		
				itemData[i].data.dwlx = AlertQueryLst[i].dwlx;
				itemData[i].data.dwclrq = AlertQueryLst[i].dwclrq;
				itemData[i].data.dwzczb = AlertQueryLst[i].dwzczb;
				itemData[i].data.dwjyfw = AlertQueryLst[i].dwjyfw;
				itemData[i].data.ddwdjjg = AlertQueryLst[i].ddwdjjg;
				itemData[i].data.dwfzrq = AlertQueryLst[i].dwfzrq;
				itemData[i].data.dwjyzt = AlertQueryLst[i].dwjyzt;
				itemData[i].data.dwlxrdh = AlertQueryLst[i].dwlxrdh;
				itemData[i].data.dwjlxryx = AlertQueryLst[i].dwjlxryx;
				itemData[i].data.dwzxsj = AlertQueryLst[i].dwzxsj;
				itemData[i].data.xxzyd = AlertQueryLst[i].xxzy;
				itemData[i].data.lxpchd = AlertQueryLst[i].lxpch;
				itemData[i].data.hskwlsh = AlertQueryLst[i].hskwlsh;	
				itemData[i].data.aac001jzbud = AlertQueryLst[i].aac001jzbu;		
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/
	/*
function selebb01(){
var bab010=document.all.bab010e.value;
var aae140 =document.all.aae140e.value;
var lxlx=document.all.lxlxe.value;
infoBB01(bab010,aae140,lxlx,infoBB01aSuss,null)
}
function infoBB01aSuss(response){
	var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list5").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.bab010e = AlertQueryLst[i].bab010;
				itemData[i].data.aab301e = AlertQueryLst[i].aab301;		
				itemData[i].data.aab004e = AlertQueryLst[i].aab004;
				itemData[i].data.aae140e = AlertQueryLst[i].aae140;
				itemData[i].data.aab051e = AlertQueryLst[i].aab051;
				itemData[i].data.aab050e = AlertQueryLst[i].aab050;
				itemData[i].data.xxzya = AlertQueryLst[i].xxzy;
				itemData[i].data.lxpcha = AlertQueryLst[i].lxpch;
				itemData[i].data.hskwlsh = AlertQueryLst[i].hskwlsh;	
				itemData[i].data.aac001jzbua = AlertQueryLst[i].aac001jzbu;		
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/
	/*function seleab01(){
	var aab001=document.all.aab001f.value;
var aab019 =document.all.aab019f.value;
var lxlx=document.all.lxlxf.value;
infoAB11(aab001,aab019,lxlx,infoAB01aSuss,null)
}
function infoAB01aSuss (response){
	var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list6").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aaz001f = AlertQueryLst[i].aac002;
				itemData[i].data.aab301f = AlertQueryLst[i].aab301;		
				itemData[i].data.aab004f = AlertQueryLst[i].aab004;
				itemData[i].data.acb019f = AlertQueryLst[i].acb019f;
				itemData[i].data.aab004f = AlertQueryLst[i].aab004f;
				itemData[i].data.aab051f = AlertQueryLst[i].baz159f;
				itemData[i].data.xxzyf = AlertQueryLst[i].xxzy;
				itemData[i].data.lxpchf = AlertQueryLst[i].lxpch;
				itemData[i].data.hskwlsh = AlertQueryLst[i].hskwlsh;	
				itemData[i].data.aac001jzbuf = AlertQueryLst[i].aac001jzbu;		
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/
	/*
function seleall(){
var aac147=document.all.aac147.value;
var hskw =document.all.hskw.value;
var lxlx=document.all.lxlx.value;
selectAll(aac147,hskw,lxlx,seleAllSuss,null);
}
function seleAllSuss(response){
	var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list1").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aac001 = AlertQueryLst[i].aac001;
				itemData[i].data.aab301 = AlertQueryLst[i].aab301;
				if(AlertQueryLst[i].aac058.substr(0,1)=="0"){
				itemData[i].data.aac058 = AlertQueryLst[i].aac058.substr(1,1)}
				else itemData[i].data.aac058 = AlertQueryLst[i].aac058;				
				itemData[i].data.aac147 = AlertQueryLst[i].aac147;
				itemData[i].data.aac003 = AlertQueryLst[i].aac003;
				itemData[i].data.aac004 = AlertQueryLst[i].aac004;
				itemData[i].data.aac005 = AlertQueryLst[i].aac005;
				itemData[i].data.aac006 = AlertQueryLst[i].aac006;
				itemData[i].data.bab004 = AlertQueryLst[i].bab004;
				itemData[i].data.aac009 = AlertQueryLst[i].aac009;
				itemData[i].data.aae006 = AlertQueryLst[i].aae006;
				itemData[i].data.aav060 = AlertQueryLst[i].aav060;
				itemData[i].data.xxzy = AlertQueryLst[i].xxzy;
				itemData[i].data.lxpch = AlertQueryLst[i].lxpch;
				itemData[i].data.hskwlsh = AlertQueryLst[i].hskwlsh;	
				itemData[i].data.aac001jzbu = AlertQueryLst[i].aac001jzbu;		
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/
/*
function selebc21(){
var aac002=document.all.aac002a.value;
var hskw =document.all.hskwa.value;
var lxlx=document.all.lxlxa.value;
infoBC21a(aac002,hskw,lxlx,infoBC21aSuss,null)
}
function infoBC21aSuss(response){
	var AlertQueryLst=response.data;
			var gridItemStore=Ext.getCmp("list2").store;
			var itemData = new Array(AlertQueryLst.length);	
			for(var i=0;i<AlertQueryLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aac002a= AlertQueryLst[i].aac002;
				itemData[i].data.aab301a = AlertQueryLst[i].aab301;		
				itemData[i].data.aac003a = AlertQueryLst[i].aac003;
				itemData[i].data.aac004a = AlertQueryLst[i].aac004;
	//			itemData[i].data.aac012a = AlertQueryLst[i].aac012;
				itemData[i].data.aab004a = AlertQueryLst[i].aab004;
				itemData[i].data.baz023a = AlertQueryLst[i].baz023;
				itemData[i].data.aae140a = AlertQueryLst[i].aae140;
				itemData[i].data.aac008a = AlertQueryLst[i].aac008;
				itemData[i].data.aac031a = AlertQueryLst[i].aac031;
				itemData[i].data.baz159a = AlertQueryLst[i].baz159;
				itemData[i].data.xxzya = AlertQueryLst[i].xxzy;
				itemData[i].data.lxpcha = AlertQueryLst[i].lxpch;
				itemData[i].data.hskwlsha = AlertQueryLst[i].hskwlsh;	
				itemData[i].data.aac001jzbua = AlertQueryLst[i].aac001jzbu;		
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
}*/

function sele(){
}
function save(){
}
function clear(){}
function compute(){
}
function query(){
}

