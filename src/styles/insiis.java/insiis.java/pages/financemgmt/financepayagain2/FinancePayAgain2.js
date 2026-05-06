function clear(){
	odin.reset();
}

function doSelect(record){
	document.all.aac001.value = record.aac001;
}

function query(){
	
	var aac001 = document.all.aac001.value;//人员ID
	var aaz001 = document.all.aaz001.value;//单位ID
	var aaa121 = '';
	var aae117 = document.all.aae117.value;//支付标记

	if(aac001==null || aac001=='')
		aac001 = -1;
	if(aaz001==null || aaz001=='')
		aaz001 = -1;
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	//根据查询条件查询财务应付主表
	getFinanceanteDefray(aac001,aaz001,aaa121,aae117,begin_date,end_date,querySuccess,null);
}

function querySuccess(response){
		var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='') {
			var ad11Data =new Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad11Data[i] = new Ext.data.Record({});
				ad11Data[i].data.check = false;
				ad11Data[i].data.ead001 = response.data[i].ead001;
				ad11Data[i].data.aaa121 = response.data[i].aaa121;
				ad11Data[i].data.aae002 = response.data[i].aae002;
				ad11Data[i].data.aab004 = response.data[i].aab004;
				ad11Data[i].data.aac001 = response.data[i].aac001;
				ad11Data[i].data.aaz001 = response.data[i].aaz001;
				ad11Data[i].data.aac003 = response.data[i].aac003;
				ad11Data[i].data.aae145 = response.data[i].aae145;
				ad11Data[i].data.ead031 = response.data[i].ead031;
				ad11Data[i].data.aae008 = response.data[i].aae008;
				ad11Data[i].data.aae009 = response.data[i].aae009;
				ad11Data[i].data.aae010 = response.data[i].aae010;
				ad11Data[i].data.aae011 = response.data[i].aae011;
				ad11Data[i].data.aae117 = response.data[i].aae117;
				ad11Data[i].data.aae036 = response.data[i].aae036;
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
		}else{
			ad11Store.removeAll();	
			
		}
}

function checkChange(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
}
 


function doRowDbClick(a,r,rowIndex){
    var grid = odin.ext.getCmp('ad11list');
    if(grid.store.getAt(rowIndex).get('check')==true){
    	document.all.aae008.value = grid.store.getAt(rowIndex).get('aae008');
		document.all.aae009.value = grid.store.getAt(rowIndex).get('aae009');
		document.all.aae010.value = grid.store.getAt(rowIndex).get('aae010');
    }
	
	
}

function save(){
		
	odin.confirm('是否确认支付信息？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}
function saveok(){

	odin.getGridJsonData("ad11list");
	var gridstore = odin.ext.getCmp('ad11list').store;
	var ead001s = "0";
	var i=0;
	var num = gridstore.getCount();
	for(i=0;i<num;i++){
		if(gridstore.getAt(i).get('check')==true){
			ead001s = ead001s+","+gridstore.getAt(i).get('ead001');
		}
		
	}
	document.all.ead001s.value=ead001s;
	odin.submit(document.financepayagain2Form,doSuccess,null);

}
function doFail(response){
   		odin.showErrorMessage(response);
    }
	
function doSuccess(rm){
		
  		odin.alert("保存成功");
		odin.reset();
	}

function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }




