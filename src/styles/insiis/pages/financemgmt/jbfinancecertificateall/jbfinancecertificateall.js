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
	document.all.aaa121_s.value = document.all.aaa121.value;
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

	odin.submit(document.all.JBFinanceCertificateAllForm,doSuccess,null);
}

function doSuccess(rm){
		odin.alert('制单成功！');
		odin.reset();
}

function getQuery(){
	var ead005 = document.all.ead005.value;
	var aaa121 = document.all.aaa121.value;
	var ead040 = document.all.ead040.value;
	var ead130 = document.all.ead130.value;
	
	var begin_time = document.all.begin_time.value;
	var end_time = document.all.end_time.value;
	if(ead005==null || ead005 ==''){
		odin.alert('账套名称不能为空!');
		return false;
	}
	getTotal(ead005,aaa121,ead040,ead130,begin_time,end_time,getTotalSucc,null);
	odin.loadPageGridWithQueryParams("ad13list",{ead005:ead005,aaa121:aaa121,ead040:ead040,ead130:ead130,begin_time:begin_time,end_time:end_time});
	
}

function getTotalSucc(response){
	document.all.total.value = Math.round(response.data*100)/100;
}

