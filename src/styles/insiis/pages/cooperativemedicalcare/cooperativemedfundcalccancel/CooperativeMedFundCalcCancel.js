//function checkPersonInfo(record){
//	document.all.aac001.value = record.aac001;
//}

function orgSucc(response){
	document.all.aaz001.value=response.data.aaz001;

}

function query(){
	var aaz001 = document.all.aaz001.value;
	var aac001 = document.all.aac001.value;
	var eac132 = document.all.eac132.value;
	var aae135 = document.all.aae135_2.value;
//	loadInsureInfo(aaz001,aac001,loadSucc,null);
	loadInsureInfo(aaz001,aac001,eac132,aae135,loadSucc,null);

}


function loadSucc(response){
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
  			gridData[i].data.aaz308=response.data[i].aaz308;
  			gridData[i].data.eaa013=response.data[i].eaa013;
  	 }
  	 gridStore.removeAll();
     gridStore.add(gridData);
}

function save(){
	var cansave=false;
	var gridItemStore=Ext.getCmp("grid").store;
		for(var i=0; i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				cansave=true;
				break;
			}
		}



	if(cansave){
		odin.getGridJsonData("grid");
		odin.submit(document.CooperativeMedFundCalcCancelFrom, saveSucc, null);	
	}else{
		alert("没有选择要取消参保人员不能保存");
		return false;
	}
	
}

function saveSucc(response)
{

//	var aaz001 = document.all.aaz001.value;
//	if(confirm("是否打印城乡居民基本医疗保险缴费汇总表？")){
//    	odin.billPrint("JX11071903","","aaz002 "+response.data,true);
//    	odin.billPrint("JX11071904","","aaz002 "+response.data,true);
//    }
	alert("保存成功");
    odin.reset();
}

function find(){
	var aa = true;
	var gridItemStore=Ext.getCmp("grid").store;
	var aae135 = document.all.aae135.value;
	var aac003 = document.all.aac003.value;
	for(var i=0; i<gridItemStore.data.length;i++){
		if(aae135!=null  &&　aae135!=""){
			if(aae135==gridItemStore.data.itemAt(i).get('aae135')){
				var row = i+1;
				alert("该人员在第"+row+"行");	
				aa = false
				break;		
			}
			continue;
		}
		if(aac003!=null  &&　aac003!=""){
			if(aac003==gridItemStore.data.itemAt(i).get('aac003')){
				var row = i+1;
				alert("该人员在第"+row+"行");	
				aa = false
				break;		
			}
			continue;
		}	
	}
	if(aa){
			alert("无该人员信息！");
	}
}	
	
function checkChange(value, params, record,rowIndex,colIndex,ds){
	var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
	
	
}

function doRowDbClick(a,rowIndex){
var grid = odin.ext.getCmp('grid');
	var check = grid.store.getAt(rowIndex).get('check');
	if(check==true){
		var aaa = document.all.yxzrs.value.trim();
		document.all.yxzrs.value = parseInt(aaa) +1;
	}
	if(check==false){
		var aaa = document.all.yxzrs.value.trim();
		document.all.yxzrs.value = parseInt(aaa) -1;
	}
}

function js(){
	var tsry=0;
	var zcry=0;
	var je=0;
	var rs=0;
	
	var gridItemStore=Ext.getCmp("grid").store;
	for(var i=0; i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')==true){
			if(gridItemStore.data.itemAt(i).get('aaz289')==2504){
				tsry = tsry + 1;
			}
			if(gridItemStore.data.itemAt(i).get('aaz289')==2501){
				zcry = zcry + 1;
			}
			rs = rs + 1;
		}
	}
	je = zcry * 260;
	
	document.all.tsry.value = tsry;
//	document.all.zcry.value = zcry;
	document.all.je.value = je;
	document.all.yxzrs.value = rs;
	
	
}

function findxx(){
	
}

function compute(){}

function clear(){}

