//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.saveSIInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveSIInfoStub.js"></script>
function saveSIInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/SaveSIInfoAction.do?method=saveSIInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

