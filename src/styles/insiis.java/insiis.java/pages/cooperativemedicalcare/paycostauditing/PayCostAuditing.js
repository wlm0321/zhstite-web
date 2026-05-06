var canQuery = false;
var querySQLSim =null; 
var fileNameSim = "缴费审核发财政信息";
function doQuery(){
	
}

function doClick(){
	
}

function orgSucc(response){
	document.all.aaz001.value=response.data.aaz001;
	query();
}


function query(){
	//alert("aaaaa");
//	var aaz001 = document.all.aaz001.value;
//	var eac132 = document.all.eac132.value;
//	var aae135 = document.all.aae135_2.value;
	//loadInsureInfo(aaz001,eac132,aae135,loadSucc,null);
	//getInsureInfo(aaz001,eac132,aae135,loadSucc,null);
	aaa();
}

function aaa(){
	var gridStore=odin.ext.getCmp("grid").store;
	            gridStore.removeAll();    
	  var sql=" select f.eaz088 ,e.eac001,e.aac003,e.aae135,d.aac001, d.aaz159,d.aaz157,d.aaz289,f.eac132,a.aae024 "
				+" from ac45 a, aa50 b, ae02 c,ac20 d,ac01 e,acn2 f "
				+" where a.aaz308 = b.aaz308 "
				+" and b.aaz002 = c.aaz002 "
				+" And a.aac001 = e.aac001 "
				+" And e.aac001 = f.aac001 "
				+" And f.aac001 = d.aac001 "
				+" And d.aae140='25' "
				+" and c.aae016 = '0' "
				+" and c.aaa121 = 'N20008' ";
	var aaz001 = document.all.aaz001.value;
		if(aaz001 != null && aaz001 != 0){
			sql=sql+" and a.aaz001=";
			sql=sql+aaz001;
		}
	canQuery=true;
	querySQLSim = sql;
	 odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
}

function loadSucc(response){
//	alert("bbbb");
     var gridStore=Ext.getCmp("grid").store;
     var gridData=new Array(response.data.length);
     var eaz088 = "";
  	 for(var i=0;i<response.data.length;i++){
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.aaz001=response.data[i].aaz001;
  			gridData[i].data.aac001=response.data[i].aac001;
  			
  			if(eaz088 != response.data[i].eaz088){					//户号如果与前面的相同就不再显示
				eaz088 = response.data[i].eaz088;
				gridData[i].data.eaz088 = eaz088;
			}else{
				gridData[i].data.eaz088 = "";
			}
			
  			gridData[i].data.aac003=response.data[i].aac003;
  			gridData[i].data.aae135=response.data[i].aae135;
  			gridData[i].data.eac001=response.data[i].eac001;
  			gridData[i].data.aaz159=response.data[i].aaz159;
  			gridData[i].data.aaz157=response.data[i].aaz157;
  			gridData[i].data.aaz289=response.data[i].aaz289;
  			gridData[i].data.eac132=response.data[i].eac132;
  	 }
  	 gridStore.removeAll();
     gridStore.add(gridData);
}

function save(){
	var aaz001 = document.all.aaz001.value;
	if(aaz001 != null && aaz001 != 0){
		
		odin.submit(document.PayCostAuditingFrom, saveSucc, null);
			
	}else{
		alert("请输入单位编码");
		return false;
	}
}
function saveSucc(response){
	alert("保存成功");
	var aaz001 = document.all.aaz001.value;
	if(confirm("是否打印城乡居民基本医疗保险缴费汇总表？")){
    	odin.billPrint("JX11071909","","aaz002 "+response.data,true);
    	odin.billPrint("JX11071910","","aaz002 "+response.data,true);
    }
	odin.reset();
}

function expPersonInfo(){
	if(!canQuery){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		////odin.alert(querySQLSim);
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
		
}

