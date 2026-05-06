function clear(){
	odin.reset();
}

function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	document.all.aac001.value =  '';	
}



function query(){
	var aac001 = document.all.aac001.value;
	if(aac001==null || aac001 ==''){
		aac001 = 0;
	}
	var aaz001 = document.all.aaz001.value;
	if(aaz001==null || aaz001 ==''){
		aaz001 = 0;
	}
	aae140 = MDParam.param1;
	var aae002 = 0;
	var ead136 = '0';
	
	getAutonomousAccountData(aaz001,aac001,aae140,aae002,ead136,querySuccess,null);
}

function querySuccess(response){
	var ad10Store = Ext.getCmp('ad10list').store;
		if (response.data != null && response.data !='') {
			var ad10Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad10Data[i] = new Ext.data.Record({});
				ad10Data[i].data.check = false;
				ad10Data[i].data.ead001 = response.data[i].ead001;
				ad10Data[i].data.aaa121 = response.data[i].aaa121;
				ad10Data[i].data.aae002 = response.data[i].aae002;
				ad10Data[i].data.aaz001 = response.data[i].aaz001;
				ad10Data[i].data.aac001 = response.data[i].aac001;
				ad10Data[i].data.aab004 = response.data[i].aab004;
				ad10Data[i].data.aac003 = response.data[i].aac003;
				ad10Data[i].data.aae140 = response.data[i].aae140;
				ad10Data[i].data.aab033 = response.data[i].aab033;
				ad10Data[i].data.aae020 = response.data[i].aae020;
				ad10Data[i].data.aae022 = response.data[i].aae022;
				ad10Data[i].data.aae024 = response.data[i].aae024;
				ad10Data[i].data.aae026 = response.data[i].aae026;
				ad10Data[i].data.aae028 = response.data[i].aae028;
				ad10Data[i].data.ead168 = response.data[i].ead168;
				ad10Data[i].data.ead169 = response.data[i].ead169;
				ad10Data[i].data.ead136 = response.data[i].ead136;
				ad10Data[i].data.aae017 = response.data[i].aae017;
				ad10Data[i].data.aae011 = response.data[i].aae011;
				ad10Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
			}
			ad10Store.removeAll();
			ad10Store.add(ad10Data);
		}else{
			ad10Store.removeAll();	
			
		}
		sum();
}

function onselect(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'  "+
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'  " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;
	   	   		
	   	   		//odin.alert(rtn);
	   	   		return rtn;
}

function doRowDbClick(a,r,rowIndex){
	var grid = odin.ext.getCmp('ad10list');
	var ead001=grid.store.getAt(rowIndex).get('ead001');
	getAccountDTO(ead001,getAccountSucc,null);
	sum();
}

function getAccountSucc(response){
	document.all.aae008.value = response.data.aae008;
	document.all.aae009.value = response.data.aae009;
	document.all.aae010.value = response.data.aae010;
}
function sum(){
	var i = 0;
	var sum = 0.00;
	var aac003='';
	var aab004='';
	var ead001='';
	var grid = odin.ext.getCmp('ad10list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += (grid.store.getAt(j).get('ead168')+grid.store.getAt(j).get('ead169'));
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
}

function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}





function doAddAll(){
	var grid = Ext.getCmp('ad10list');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
	sum();
}

function doRemoveAll(){
	var grid = Ext.getCmp('ad10list');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
	sum();
}


function save(){
	odin.confirm('是否确认支付？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}
function saveok(){
	document.all.aaa121.value =  MDParam.param2;
	odin.getGridJsonData("ad10list");
	
	odin.submit(document.fundentrybackpayform,doSuccess,null);
}
function doSuccess(rm){
	odin.alert("保存成功");
	odin.reset();
	//query();
}

function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }
    
function showDetails(grid,rowIndex,e){
	var record = grid.store.data.itemAt(rowIndex);
	var ead001 = record.data.ead001;
	var rs=window.showModalDialog(contextPath+"/pages/financemgmt/fundentrybyself/PayDetails.jsp?ead001="+ead001,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");		
}
      //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
    }



