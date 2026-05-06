//ODA Generated JavaScript Stub for HospitalizeVerifyVS.java.changeFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="changeFundStub.js"></script>
function changeFund(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeverify/ChangeFundAction.do?method=changeFund',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

