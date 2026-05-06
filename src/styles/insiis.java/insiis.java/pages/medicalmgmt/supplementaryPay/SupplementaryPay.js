	/**
	 * 追款为负数，付款为正数
	 */
	function clear(){
		odin.reset();
	}
	
	function checkRetrieAdminAudit(response){
		var aac001=response.aac001;
		var aac003=response.aac003;
		var eaz050=document.all.eaz050.value;
		document.all.aac001.value=aac001;
	    document.all.aac003.value=aac003;
	    document.all.eac001.value=response.eac001;
	    query();
	    getCardInfo(aac001,eaz050,getCardInfoSuccess,null);
	}

	function query(){
		var sql="select nvl(k.aae016,'0') aae016,aaz328,a.aac001,eac001,aac003,aaz107,aae044,ake008,akc265,akc266,k.aae013,aae145," +
				" s.operatorname aae011,to_char(k.aae036,'yyyy-mm-dd') aae036 ,k.aae140 " +
				" from kc50 k,ac01 a,sysuser s " +
				" where a.aac001(+)=k.aac001 and s.username=k.aae011 and k.aae100='1' and k.aae016<>'2' ";
		var aac001=document.all.aac001.value;
		if(aac001!=''&&aac001!=null){
			sql +=  ' and k.aac001='+aac001;
		}
		var aaz107=document.all.aaz107.value;
		if(aaz107!=''&&aaz107!=null){
			sql +=  ' and k.aaz107='+aaz107;
		}
		var aaa121=document.all.aaa121.value;
		if(aaa121!=''&&aaa121!=null){
			sql +=  " and k.aaa121='"+aaa121+"' ";
		}
		if((aac001==''||aac001==null)&&(aaz107==''||aaz107==null)){
			alert("请选择人员或医疗机构再查询");
			return false;
		}
		var params = {};
	    	params.querySQL = sql;
	    	params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('kc50grid', params);
	}

	//根据属性查询银行卡信息
	function getBankInfo(){
		var aac001=document.all.aac001.value;
		var eaz050=document.all.eaz050.value;
		if(aac001!=null && aac001!=""){
			getCardInfo(aac001,eaz050,getCardInfoSuccess,null);
		}
	}

	function getCardInfoSuccess(response){
		if (response.data.kc54.length>0) {
			document.all.eaz049.value=response.data.kc54[0].eaz049;
			odin.setSelectValue("aae008",response.data.kc54[0].aae008);
			var aae009=response.data.kc54[0].aae009;
			if(aae009!=""){
				document.all.aae009.value=aae009;
			} else {
				document.all.aae009.value=response.data.kc54[0].eac014;
			}
			document.all.aae010.value=response.data.kc54[0].aae010;
		} else {
			document.all.eaz049.value="";
			document.all.aae008.value="";
			document.all.aae009.value="";
			document.all.aae010.value="";
		}
	}

	function savenew(){
	var aaz328=document.all.aaz328.value;
	if(aaz328){
		alert("请点击修改按钮");
		return false;
	}else{
		document.all.aaz328.value=0;
		validate();
		}
	}

	function update(){
		var aaz328=document.all.aaz328.value;
		if(aaz328>0){
			validate();
		}
		else{
			alert("请双击一条记录修改后再更新！");
			return false;
		}
	}

	function validate(){
		var aaa121=document.all.aaa121.value;
		if(aaa121=='K10069'){//补支
			if(document.all.akc2651.value==''||document.all.akc2651.value==null){
				alert('补支对象不能为空');
				return false;
			}
		} else {
			if(document.all.akc2652.value==''||document.all.akc2652.value==null){
				alert('追款对象不能为空');
				return false;
			}
		}
		var ake008=document.all.ake008.value;
		if(aaa121=='K10070'&&ake008>0){
			alert('追款金额要为负数,请确认');
			return false;
		}
		if(aaa121=='K10069'&&ake008<0){
			alert('付款金额要为正数,请确认');
			return false;
		}
		if(document.all.sakb020.value==''||document.all.sakb020.value==null){
			document.all.aae044.value='';
			document.all.aaz107.value='';
		}
		odin.submit(document.all.SupplementaryPayForm,savesuccess,null);
	}

	function savesuccess(response){
		var aaz328=document.all.aaz328.value;
		if(aaz328>0){
			alert("更新成功");
		}
		else{
			alert("保存成功");
		}
	    clear();
	}
	
	function reset(){
		document.all.aaz107.value = "";
		document.all.aae044.value = "";
		odin.setSelectValue('sakb020',"");
		document.all.ake008.value = "";
		odin.setSelectValue("akc265","");
		document.all.akc265s.value = "";
		odin.setSelectValue("akc266","");
		odin.setSelectValue("aae145","");
		document.all.aae013.value = "";
	}
	
	function getInfo1(record,index){
	//	alert(document.all.sakb020.value+"|"+document.all.aae044.value+"|"+document.all.aaz107.value);
		document.all.aae044.value=record.get('value');
		document.all.aaz107.value=record.get('key');
	 	odin.setSelectValue("sakb020",record.get('value'));	
	}
	
	function openHospitalInfoCommonQuery(){
		var aac001=document.all.aac001.value;
		var aka130=null;
		var aae030=null;
		var aae031=null;
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
		if(rs){
			document.all.aae044.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("sakb020",rs.aae044);
		}
	}
	
	var per;//性质：1个人，2单位
	function costList(costlist,params,record,rowIndex){
		var row= rowIndex;
		var aaz328=record.data.aaz328;
		per=record.data.akc265;
		var fla='打印';
		if(aaz328==null){
			fla="";
		}
	    return "<a href='javascript:showDetail("+aaz328+")'>"+fla+"</a>";	
	}
	
	function showDetail(aaz328){
		var aaa121=document.all.aaa121.value;
		if(aaa121=='K10069'){
			if(per=='1'){
				odin.billPrint("JX03010041","","aaz328 "+aaz328,true);
			}
			else{
				odin.billPrint("JX03010040","","aaz328 "+aaz328,true);
			}
		}
		if(aaa121=='K10070'){
			if(per=='1'){
	//			odin.billPrint("JX03010042","","aaz328 "+aaz328,true);
				odin.billPrint("JX03010047","","aaz328 "+aaz328,true);
			}
			else{
	//			odin.billPrint("JX03010043","","aaz328 "+aaz328,true);
				odin.billPrint("JX03010048","","aaz328 "+aaz328,true);
			}
		}
	}
	
	function doDbClick(grid,rowIndex,event){
		var ds = grid.store.data;
		var aae016 = ds.itemAt(rowIndex).get("aae016");
		if(aae016=='1'){
			alert('已审核通过的数据不能修改');
			return false;
		}
		var aaz328 = ds.itemAt(rowIndex).get("aaz328");
	//	var aac001 = ds.itemAt(rowIndex).get("aac001");
	//	var aac003 = ds.itemAt(rowIndex).get("aac003");
	//	var eac001 = ds.itemAt(rowIndex).get("eac001");
		var aaz107 = ds.itemAt(rowIndex).get("aaz107");
		var aae044 = ds.itemAt(rowIndex).get("aae044");
		var ake008 = ds.itemAt(rowIndex).get("ake008");
		var akc265 = ds.itemAt(rowIndex).get("akc265");
		var akc266 = ds.itemAt(rowIndex).get("akc266");
		var aae145 = ds.itemAt(rowIndex).get("aae145");
		var aae013 = ds.itemAt(rowIndex).get("aae013");
		var aae140 = ds.itemAt(rowIndex).get("aae140");
		document.all.aaz328.value = aaz328;
	//	document.all.aac001.value = aac001;
	//	document.all.aac003.value = aac003;
	//	document.all.eac001.value = eac001;
		if(aaz107!=null){
			document.all.aaz107.value = aaz107;
			document.all.aae044.value = aae044;
			odin.setSelectValue('sakb020',aae044);
		}
		document.all.ake008.value = ake008;
		odin.setSelectValue("akc2651",akc265);
		document.all.akc265.value=document.all.akc2651.value;
		odin.setSelectValue("akc266",akc266);
		//odin.setSelectValue('aae145',aae145);
		odin.setSelectValue('aae140',aae140);
		if(aae013!=null){
			document.all.aae013.value = aae013;
		}
	}
	
	function changeakc2651(){
		document.all.akc265.value=document.all.akc2651.value;
	}
	
	function changeakc2652(){
		document.all.akc265.value=document.all.akc2652.value;
	}



