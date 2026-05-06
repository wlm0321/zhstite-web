//ODA Generated JavaScript Stub for specialPersonConfirmReturnVS.java.getReturnInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getReturnInfoStub.js"></script>
function getReturnInfo(aac001,aaz001,eac130,eac131,eac177,eac181,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac130 = eac130;
  ODA_TRANSMIT_OBJECT.eac131 = eac131;
  ODA_TRANSMIT_OBJECT.eac177 = eac177;
  ODA_TRANSMIT_OBJECT.eac181 = eac181;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialPersonConfirmReturn/GetReturnInfoAction.do?method=getReturnInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

