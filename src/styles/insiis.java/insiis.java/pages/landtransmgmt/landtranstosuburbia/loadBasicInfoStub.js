//ODA Generated JavaScript Stub for LandtransToSuburbiaVS.java.loadBasicInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicInfoStub.js"></script>
function loadBasicInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtranstosuburbia/LoadBasicInfoAction.do?method=loadBasicInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

