//ODA Generated JavaScript Stub for SpecialPersonConfirmVS.java.getPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoStub.js"></script>
function getPersonInfo(jfnd,lx,eac130,eac131,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.jfnd = jfnd;
  ODA_TRANSMIT_OBJECT.lx = lx;
  ODA_TRANSMIT_OBJECT.eac130 = eac130;
  ODA_TRANSMIT_OBJECT.eac131 = eac131;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialPersonConfirm/GetPersonInfoAction.do?method=getPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

