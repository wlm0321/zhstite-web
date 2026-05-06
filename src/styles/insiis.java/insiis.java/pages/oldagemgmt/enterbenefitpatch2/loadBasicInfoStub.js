//ODA Generated JavaScript Stub for EnterbenefitpatchVS2.java.loadBasicInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicInfoStub.js"></script>
function loadBasicInfo(aac001,aaz001,eab009,aae008,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.aae008 = aae008;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitpatch2/LoadBasicInfoAction.do?method=loadBasicInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

