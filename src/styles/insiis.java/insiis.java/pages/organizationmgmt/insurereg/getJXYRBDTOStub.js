//ODA Generated JavaScript Stub for InsureRegVS.java.getJXYRBDTO
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJXYRBDTOStub.js"></script>
function getJXYRBDTO(aab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetJXYRBDTOAction.do?method=getJXYRBDTO',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

