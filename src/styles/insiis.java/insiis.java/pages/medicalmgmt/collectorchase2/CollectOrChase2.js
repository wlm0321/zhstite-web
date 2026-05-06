	/**
	 * 追款为负数，付款为正数
	 */
	function clear(){
		odin.reset();
	}
	
	function doSelect(response){
		var aac001=response.aac001;
		var aac003=response.aac003;
		document.all.aac001.value=aac001;
	    document.all.aac003.value=aac003;
	    document.all.eac001.value=response.eac001;
	    query();
	}

	function query(){
		var sql="select k.eaz002,k.aae016,aaz328,a.aac001,eac001,aac003,ake008,ake009,ake010,ake011,akc264,akc265,akc266,k.aae013," +
				" s.operatorname aae011,to_char(k.aae036,'yyyy-mm-dd') aae036 " +
				" from kc59 k,ac01 a,sysuser s " +
				" where a.aac001(+)=k.aac001 and s.username=k.aae011 and k.aae100='1' and k.eaz002<>'2' and k.aae016<>'2' ";
		var aac001=document.all.aac001.value;
		if(aac001!=''&&aac001!=null){
			sql +=  ' and k.aac001='+aac001;
		}
		var aaa121=document.all.aaa121.value;
		if(aaa121!=''&&aaa121!=null){
			sql +=  " and k.aaa121='"+aaa121+"' ";
		}
		if((aac001==''||aac001==null)){
			alert("请选择人员再查询");
			return false;
		}
		var params = {};
	    	params.querySQL = sql;
	    	params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('kc59grid', params);
	}
	
	function getAaa121(){
		var akc264=document.all.akc264.value;
		if (akc264=="20"){
			document.all.aaa121.value="K10070";
		} else {
			document.all.aaa121.value="K10078";
		}
	}

	function save(){
		document.all.aaz328.value=0;
		validate();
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
			if(document.all.aac001.value==''||document.all.aac001.value==null){
				alert('追款对象不能为空');
				return false;
			}
		var ake008=document.all.ake008.value;
		var ake009=document.all.ake009.value;
		var ake010=document.all.ake010.value;
		var ake011=document.all.ake011.value;
		if((aaa121=='K10070'||aaa121=='K10078')&&ake008<0||ake009<0||ake010<0||ake011<0){
			alert('追款金额要为正数数,请确认');
			return false;
		}
		var akc265 = document.all.akc265.value;
		odin.submit(CollectOrChase2Form,savesuccess,null);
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
		if(aaa121=='K10070'||aaa121=='K10078'){
//			if(per=='1'){
	//			odin.billPrint("JX03010042","","aaz328 "+aaz328,true);
				odin.billPrint("JX03010047","","aaz328 "+aaz328,true);
//			}
//			else{
//	//			odin.billPrint("JX03010043","","aaz328 "+aaz328,true);
//				odin.billPrint("JX03010048","","aaz328 "+aaz328,true);
//			}
		}
	}
	
	function doDbClick(grid,rowIndex,event){
		var ds = grid.store.data;
		var aae016 = ds.itemAt(rowIndex).get("aae016");
		if(aae016=='1'){
			alert('已复核通过的数据不能修改');
			return false;
		}
		var eaz002 = ds.itemAt(rowIndex).get("eaz002");
		if(eaz002=='1'){
			alert('已审核通过的数据不能修改');
			return false;
		}
		var aaz328 = ds.itemAt(rowIndex).get("aaz328");
		var ake008 = ds.itemAt(rowIndex).get("ake008");
		var ake009 = ds.itemAt(rowIndex).get("ake009");
		var ake010 = ds.itemAt(rowIndex).get("ake010");
		var ake011 = ds.itemAt(rowIndex).get("ake011");
		var akc264 = ds.itemAt(rowIndex).get("akc264");
		var akc265 = ds.itemAt(rowIndex).get("akc265");
		var akc266 = ds.itemAt(rowIndex).get("akc266");
		var aae013 = ds.itemAt(rowIndex).get("aae013");
		document.all.aaz328.value = aaz328;
	//	document.all.aac001.value = aac001;
	//	document.all.aac003.value = aac003;
	//	document.all.eac001.value = eac001;
		document.all.ake008.value = ake008;
		document.all.ake009.value = ake009;
		document.all.ake010.value = ake010;
		document.all.ake011.value = ake011;
		odin.setSelectValue("akc264",akc264);
		odin.setSelectValue("akc265",akc265);
		document.all.akc266.value = akc266;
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


function doReset(){
	odin.reset();
}


