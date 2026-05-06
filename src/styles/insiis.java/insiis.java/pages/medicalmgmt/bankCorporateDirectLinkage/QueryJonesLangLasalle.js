function queryProvince(){
	
	queryProvinceCode("2",null,null);
	
}
function queryCity(){
	
	var qcDTO = {};
		qcDTO.bankType = document.all.bankType.value;
		qcDTO.provinceCode = document.all.provinceCode.value;
		
	if(qcDTO.bankType != "" && qcDTO.provinceCode != ""){
		
		queryCityCode(qcDTO,getCityinfo,null);
	}
	
}
function queryUnionBankNo(){
	
	odin.submit(document.all.QueryUnionBankNoForm,showUnionBankNo,null)
	
}
function getCityinfo(){
	
	var provinceCode = document.all.provinceCode.value;
	
	filter="aaa105='"+provinceCode+"'";
	odin.loadDataForSelectStore('cityCode','CITYCODE',null,filter);
	odin.setSelectValue("cityCode","");
}
function showUnionBankNo(response){
	
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.unionBankNo=(response.data[i]).unionBankNo;
		grid1Data[i].data.bankName=(response.data[i]).bankName;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

