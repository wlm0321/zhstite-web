var choose=false;
function clear(){
	odin.reset();
}

function open(){
	var a = document.all.aaa121.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAD121&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.dis_aaa121.value = rs.value;
		document.all.aaa121.value = rs.key;
	}else{
		document.all.dis_aaa121.value = '';
		document.all.aaa121.value = '';
	}
	
}

function doAddAll(){
	var grid = Ext.getCmp('ad13list');
	var grids = Ext.getCmp('ad13lists');
	var data = grid.store.data;
	var flag = false;
	for (var i = 0; i < grid.store.getCount(); i++){
		if(grids.store.getCount()==0){
				odin.addGridRowData('ad13lists',{ead028:data.itemAt(i).get('ead028'),aaa121:data.itemAt(i).get('aaa121'),
				ead041:data.itemAt(i).get('ead041'),ead040:data.itemAt(i).get('ead040'),ead014:data.itemAt(i).get('ead014'),
				ead131:data.itemAt(i).get('ead131'),aae008:data.itemAt(i).get('aae008'),
				aae009:data.itemAt(i).get('aae009'),aae010:data.itemAt(i).get('aae010'),
				aae036:data.itemAt(i).get('aae036'),aae011:data.itemAt(i).get('aae011'),
				ead130:data.itemAt(i).get('ead130'),aae013:data.itemAt(i).get('aae013')});
		}
		for (var j = 0; j < grids.store.getCount(); j++){
			if (grid.store.getAt(i).get('ead028') == grids.store.getAt(j).get('ead028')){
				flag = false;
				break;
			}else{
				flag = true;
			}
		}
		if(flag){
			odin.addGridRowData('ad13lists',{ead028:data.itemAt(i).get('ead028'),aaa121:data.itemAt(i).get('aaa121'),
			ead041:data.itemAt(i).get('ead041'),ead040:data.itemAt(i).get('ead040'),ead014:data.itemAt(i).get('ead014'),
			ead131:data.itemAt(i).get('ead131'),aae008:data.itemAt(i).get('aae008'),
			aae009:data.itemAt(i).get('aae009'),aae010:data.itemAt(i).get('aae010'),
			aae036:data.itemAt(i).get('aae036'),aae011:data.itemAt(i).get('aae011'),
			ead130:data.itemAt(i).get('ead130'),aae013:data.itemAt(i).get('aae013')});
		}
	}
	grid.store.removeAll();
}

function doRemoveAll(){
	var grid = Ext.getCmp('ad13list');
	var grids = Ext.getCmp('ad13lists');
	var data = grids.store.data;
	var flag = false;
	for (var i = 0; i < grids.store.getCount(); i++){
		if(grid.store.getCount()==0){
				odin.addGridRowData('ad13list',{ead028:data.itemAt(i).get('ead028'),aaa121:data.itemAt(i).get('aaa121'),
				ead041:data.itemAt(i).get('ead041'),ead040:data.itemAt(i).get('ead040'),ead014:data.itemAt(i).get('ead014'),
				ead131:data.itemAt(i).get('ead131'),aae008:data.itemAt(i).get('aae008'),
				aae009:data.itemAt(i).get('aae009'),aae010:data.itemAt(i).get('aae010'),
				aae036:data.itemAt(i).get('aae036'),aae011:data.itemAt(i).get('aae011'),
				ead130:data.itemAt(i).get('ead130'),aae013:data.itemAt(i).get('aae013')});
		}
		for (var j = 0; j < grid.store.getCount(); j++){
			if (grids.store.getAt(i).get('ead028') == grid.store.getAt(j).get('ead028')){
				flag = false;
				break;
			}else{
				flag = true;
			}
		}
		if(flag){
			odin.addGridRowData('ad13list',{ead028:data.itemAt(i).get('ead028'),aaa121:data.itemAt(i).get('aaa121'),
			ead041:data.itemAt(i).get('ead041'),ead040:data.itemAt(i).get('ead040'),ead014:data.itemAt(i).get('ead014'),
			ead131:data.itemAt(i).get('ead131'),aae008:data.itemAt(i).get('aae008'),
			aae009:data.itemAt(i).get('aae009'),aae010:data.itemAt(i).get('aae010'),
			aae036:data.itemAt(i).get('aae036'),aae011:data.itemAt(i).get('aae011'),
			ead130:data.itemAt(i).get('ead130'),aae013:data.itemAt(i).get('aae013')});
		}
	}
	grids.store.removeAll();
}



function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
}

function save(){
	var ead005 = document.all.ead005.value;
	var ead154 = document.all.ead154.value;
	var ead153 = document.all.ead153.value;
	if(ead005 ==null || ead005==''){
		odin.alert('账套名称不能为空');
		return false;
	}
	if(ead154 ==null || ead154==''){
		odin.alert('附单张数不能为空');
		return false;
	}
	if(ead154 <=0){
		odin.alert('附单张数不能必须大于0');
		return false;
	}
	if(ead153 ==null || ead153==''){
		odin.alert('制单日期不能为空');
		return false;
	}
	var j = Ext.getCmp('ad13lists').store.getCount();
	if(j==null || j=='' || j<=0){
		odin.alert("不存在需要制作凭证的数据");
       	return false; 
	}
	if(browse()){
		alert("1");
		odin.getGridJsonData("ad13lists");
		odin.submit(MzFinanceCertificateAllForm,doSuccess,null);
	}	
}

function doSuccess(rm){
		odin.alert('制单成功！');
		//odin.reset();
		var addStore2 = Ext.getCmp('ad13lists').store;
    	 addStore2.removeAll();
		getQuery();
		
}



function getQuery(){
	var ead005 = document.all.ead005.value;
	var aaa121 = document.all.aaa121.value;
	var ead040 = document.all.ead040.value;
	var ead130 = document.all.ead130.value;
	var ead041s=document.all.ead041s.value;
	var eac001 = document.all.eac001.value;
	var begin_time = document.all.begin_time.value;
	var end_time = document.all.end_time.value;
	var aaa122=MDParam.param2;
	if(ead005==null || ead005 ==''){
		odin.alert('账套名称不能为空!');
		return false;
	}	
	getAd13(ead005,aaa121,ead040,ead130,begin_time,end_time,ead041s,aaa122,eac001,querySuccess,null);
}

function querySuccess(response){
		var ad13Store = Ext.getCmp("ad13list").store;
		if (response.data != null && response.data !='') {
			var ad13Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad13Data[i] = new Ext.data.Record({});
				ad13Data[i].data.ead028 = response.data[i].ead028;
				ad13Data[i].data.aaa121 = response.data[i].aaa121;
				ad13Data[i].data.aae013 = response.data[i].aae013;
				ad13Data[i].data.ead041 = response.data[i].ead041;
				ad13Data[i].data.ead040 = response.data[i].ead040;
				ad13Data[i].data.ead014 = response.data[i].ead014;
				ad13Data[i].data.ead131 = response.data[i].ead131;	
				ad13Data[i].data.aae008 = response.data[i].aae008;
				ad13Data[i].data.aae010 = response.data[i].aae010;
				ad13Data[i].data.aae009 = response.data[i].aae009;
				ad13Data[i].data.aae036 = response.data[i].aae036;
				ad13Data[i].data.aae011 = response.data[i].aae011;
				ad13Data[i].data.ead130 = response.data[i].ead130;
			}
			ad13Store.removeAll();
			ad13Store.add(ad13Data);
			
		}else{
			ad13Store.removeAll();		
		}
		Ext.getCmp('mygroupBox2').show();
		Ext.getCmp('mygroupBox1').collapse();
}



function doRowClick(grid,rowIndex,event){
	var data = grid.store.data;
	var ead028 = data.itemAt(rowIndex).get('ead028');
	for (i = 0; i < Ext.getCmp('ad13lists').store.getCount(); i++) {
		if (Ext.getCmp('ad13lists').store.getAt(i).get('ead028') == ead028) {
			odin.alert("制作凭证中已存在该数据");
			return false;
		}
	}
	if(MDParam.param2!='K'){
		odin.setSelectValue("ead040",data.itemAt(rowIndex).get('ead040'));
	}
	//odin.setSelectValue("ead040",data.itemAt(rowIndex).get('ead040'));
	document.all.aaa121.value=data.itemAt(rowIndex).get('aaa121');
	odin.addGridRowData('ad13lists',{ead028:data.itemAt(rowIndex).get('ead028'),aaa121:data.itemAt(rowIndex).get('aaa121'),
	ead041:data.itemAt(rowIndex).get('ead041'),ead040:data.itemAt(rowIndex).get('ead040'),ead014:data.itemAt(rowIndex).get('ead014'),
	ead131:data.itemAt(rowIndex).get('ead131'),aae008:data.itemAt(rowIndex).get('aae008'),
	aae009:data.itemAt(rowIndex).get('aae009'),aae010:data.itemAt(rowIndex).get('aae010'),
	aae036:data.itemAt(rowIndex).get('aae036'),aae011:data.itemAt(rowIndex).get('aae011'),
	ead130:data.itemAt(rowIndex).get('ead130'),aae013:data.itemAt(rowIndex).get('aae013')});
	grid.store.remove(grid.store.getAt(rowIndex));
}
function doRowRemove(grid,rowIndex,event){
	var data = grid.store.data;
	var ead028 = data.itemAt(rowIndex).get('ead028');
	var status = true;
	for (i = 0; i < Ext.getCmp('ad13list').store.getCount(); i++) {
		if (Ext.getCmp('ad13list').store.getAt(i).get('ead028') == ead028) {
			status = false;
			break;
		}else{
			status = true;
		}
	}
	if(status){
		odin.addGridRowData('ad13list',{ead028:data.itemAt(rowIndex).get('ead028'),aaa121:data.itemAt(rowIndex).get('aaa121'),
		ead041:data.itemAt(rowIndex).get('ead041'),ead040:data.itemAt(rowIndex).get('ead040'),ead014:data.itemAt(rowIndex).get('ead014'),
		ead131:data.itemAt(rowIndex).get('ead131'),aae008:data.itemAt(rowIndex).get('aae008'),
		aae009:data.itemAt(rowIndex).get('aae009'),aae010:data.itemAt(rowIndex).get('aae010'),
		aae036:data.itemAt(rowIndex).get('aae036'),aae011:data.itemAt(rowIndex).get('aae011'),
		ead130:data.itemAt(rowIndex).get('ead130'),aae013:data.itemAt(rowIndex).get('aae013')});
	}
	grid.store.remove(grid.store.getAt(rowIndex));
}

function browse(){
	var j = Ext.getCmp('ad13lists').store.getCount();
	var ead028_s ='';
	var aaa121 = document.all.aaa121.value;
	 var ead005 =document.all.ead005.value;
	var ead040 = document.all.ead040.value;
	if(j==null || j=='' || j<=0){
		odin.alert("不存在需要制作凭证的数据");
       	return false; 
	}
	for(i=0;i<j;i++){
	  if(i==j-1){
	  	ead028_s = ead028_s+Ext.getCmp('ad13lists').store.getAt(i).get('ead028');
	  }else{
	  	ead028_s = ead028_s+Ext.getCmp('ad13lists').store.getAt(i).get('ead028')+',';
	  }
	}
	
	if(i>325){
		BrowseFinanceCertificate(ead028_s,ead005,aaa121,ead040,BrowseFinanceCertificateSuccess,null);
	}else{
		return window.showModalDialog("../financecertificate/browse.jsp?ead028_s="+ead028_s+"&ead005="+ead005+"&aaa121='"+aaa121+"'&ead040='"+ead040+"'",null,"help:no;status:no;dialogWidth:70;dialogHeight:35");
	}
	
}

function BrowseFinanceCertificateSuccess(){
	odin.confirm('是否确定制作财务凭证？',function(btn){     
	if(btn=='ok'){
		choose = true;
		odin.getGridJsonData("ad13lists");
		odin.submit(document.createFinanceCertificateForm,doSuccess,null);
	}else{
		choose =  false;
	}
	},'提示');
}



