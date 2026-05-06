function clear(){
	odin.reset();
}

function openaaa157(){
	var a = document.all.aaa157.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA157&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.dis_aaa157.value = rs.value;
		document.all.aaa157.value = rs.key;
	}else{
		document.all.dis_aaa157.value = '';
		document.all.aaa157.value = '';
	}
}

function openHospitalInfoCommonQuery(){
  	    
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+null+"&b="+null+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.aae044.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
		}	
}

function openaaa121(){
	var a = document.all.aaa121.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA121&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	
	if(rs!=null){
		document.all.dis_aaa121.value = rs.value;
		document.all.aaa121.value = rs.key;
	}else{
		document.all.dis_aaa121.value = '';
		document.all.aaa121.value = '';
	}
}

function openaab019(){
	var a = document.all.aab019.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAB019&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	
	if(rs!=null){
		document.all.dis_aab019.value = rs.value;
		document.all.aab019.value = rs.key;
	}else{
		document.all.dis_aab019.value = '';
		document.all.aab019.value = '';
	}
}

function openaab020(){
	var a = document.all.aab020.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAB020&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	
	if(rs!=null){
		document.all.dis_aab020.value = rs.value;
		document.all.aab020.value = rs.key;
	}else{
		document.all.dis_aab020.value = '';
		document.all.aab020.value = ''
	}
}

function openeab009(){
	var a = document.all.eab009.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAB009&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	
	if(rs!=null){
		document.all.dis_eab009.value = rs.value;
		document.all.eab009.value = rs.key;
	}else{
		document.all.dis_eab009.value = '';
		document.all.eab009.value = '';
	}
}

function getQuery(){
	var ead005 = document.all.ead005.value;
	query(ead005,querySuccess,null);
}

function querySuccess(response){
	var ad02Store = Ext.getCmp("ad02list").store;
		if (response.data != null && response.data !='') {
			var ad02Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad02Data[i] = new Ext.data.Record({});
				ad02Data[i].data.ead003 = response.data[i].ead003;
				ad02Data[i].data.ead005 = response.data[i].ead005;
				ad02Data[i].data.ead004 = response.data[i].ead004;
				ad02Data[i].data.ead006 = response.data[i].ead006;
				ad02Data[i].data.ead007 = response.data[i].ead007;
				ad02Data[i].data.ead008 = response.data[i].ead008;	
				ad02Data[i].data.ead009 = response.data[i].ead009;
				ad02Data[i].data.ead010 = response.data[i].ead010;
				ad02Data[i].data.ead011 = response.data[i].ead011;
				ad02Data[i].data.aaa157_s = response.data[i].aaa157_s;
				ad02Data[i].data.aaa157 = response.data[i].aaa157;
				ad02Data[i].data.aaa121_s = response.data[i].aaa121_s;
				ad02Data[i].data.aaa121 = response.data[i].aaa121;
				ad02Data[i].data.aab019_s = response.data[i].aab019_s;
				ad02Data[i].data.aab019 = response.data[i].aab019;
				ad02Data[i].data.aab020_s = response.data[i].aab020_s;
				ad02Data[i].data.aab020 = response.data[i].aab020;	
				ad02Data[i].data.eab009 = response.data[i].eab009;
				if(response.data[i].aaz107!=0 || response.data[i].aaz107!='')	
					ad02Data[i].data.aaz107 = response.data[i].aaz107;	
				ad02Data[i].data.aae100 = response.data[i].aae100;	
				ad02Data[i].data.ead166 = response.data[i].ead166;	
				ad02Data[i].data.ead149 = response.data[i].ead149;	
			}
			ad02Store.removeAll();
			ad02Store.add(ad02Data);
		}else{
			ad02Store.removeAll();		
		}
}

function doRowDClick(grid,rowIndex,event){ 	
	var ead003=grid.store.getAt(rowIndex).get('ead003');
	load(ead003,loadSuccess,null);
}


function loadSuccess(response){
	document.all.ead003.value = response.data.ead003;
	odin.setSelectValue('ead005',response.data.ead005);
	document.all.ead004.value = response.data.ead004;
	document.all.ead006.value = response.data.ead006;
	if (response.data.aaz107 == 0 || response.data.aaz107 == '') {
		document.all.aaz107.value = null;
		document.all.aae044.value = '';
	}
	else {
		document.all.aaz107.value = response.data.aaz107;
		document.all.aae044.value = response.data.aae044;
	}
	
	odin.setSelectValue('ead007',response.data.ead007);
	odin.setSelectValue('ead008',response.data.ead008);
	odin.setSelectValue('ead009',response.data.ead009);
	odin.setSelectValue('ead010',response.data.ead010);
	
	odin.setSelectValue('ead011',response.data.ead011);
	document.all.dis_aaa157.value = response.data.aaa157_s;
	document.all.aaa157.value = response.data.aaa157;
	document.all.dis_aaa121.value = response.data.aaa121_s;
	document.all.aaa121.value = response.data.aaa121;
	document.all.dis_aab019.value = response.data.aab019_s;
	document.all.aab019.value = response.data.aab019;
	document.all.dis_aab020.value = response.data.aab020_s;
	document.all.aab020.value = response.data.aab020;
	document.all.dis_eab009.value = response.data.eab009_s;
	document.all.eab009.value = response.data.eab009;
	odin.setSelectValue('aae100',response.data.aae100);
	odin.setSelectValue('ead166',response.data.ead166);
	odin.setSelectValue('ead149',response.data.ead149);
}

function getSave(){
	var ead003 = document.all.ead003.value;
	var ead005 = document.all.ead005.value;
	var ead004 = document.all.ead004.value;
	var ead007 = document.all.ead007.value;
	var ead008 = document.all.ead008.value;
	var ead009 = document.all.ead009.value;
	var ead010 = document.all.ead010.value;
	var ead011 = document.all.ead011.value;
	var aae100 = document.all.aae100.value;
	var ead149 = document.all.ead149.value;
	var aaa157 = document.all.aaa157.value;
	if(ead003==null || ead003==''){
		document.all.ead003.value = 0;
	}
	if(ead005==null || ead005==''){
		odin.alert('账套名称不能为空');
		return false;
	}
	
	if(ead004==null || ead004==''){
		odin.alert('科目编码不能为空');
		return false;
	}
	if(ead007==null || ead007==''){
		odin.alert('是否部门核算不能为空');
		return false;
	}
	if(ead008==null || ead008==''){
		odin.alert('是否项目核算不能为空');
		return false;
	}
	if(ead009==null || ead009==''){
		odin.alert('是否客户往来不能为空');
		return false;
	}
	if(ead010==null || ead010==''){
		odin.alert('是否供应商往来不能为空');
		return false;
	}
	if(ead011==null || ead011==''){
		odin.alert('借贷方向不能为空');
		return false;
	}
	if(aaa157==null || aaa157==''){
		odin.alert('基金款项代码不能为空');
		return false;
	}
	if(aae100==null || aae100==''){
		odin.alert('当前有效标记不能为空');
		return false;
	}
	if(ead149==null || ead149==''){
		odin.alert('导出汇总标记不能为空');
		return false;
	}
	odin.submit(document.financeSubjectForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("保存成功");
  		getQuery();
		document.all.ead003.value = null;
}

function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}
	



