//ODA Generated JavaScript Stub for MedicalQueryVS.java.getAccountDetailInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAccountDetailInfoStub.js"></script>
function getAccountDetailInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalquery/GetAccountDetailInfoAction.do?method=getAccountDetailInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

