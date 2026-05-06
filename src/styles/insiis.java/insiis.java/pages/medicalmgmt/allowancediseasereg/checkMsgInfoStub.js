//ODA Generated JavaScript Stub for AllowanceDiseaseRegVS.java.checkMsgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMsgInfoStub.js"></script>
function checkMsgInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allowancediseasereg/CheckMsgInfoAction.do?method=checkMsgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

