//ODA Generated JavaScript Stub for DrugRecordRegQueryVS.java.getHospital
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHospitalStub.js"></script>
function getHospital(ekc207,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ekc207 = ekc207;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/drugrecordregQuery/GetHospitalAction.do?method=getHospital',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

