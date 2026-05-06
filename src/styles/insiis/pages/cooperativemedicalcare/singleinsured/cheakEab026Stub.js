//ODA Generated JavaScript Stub for NewPeopleVS.java.cheakEab026
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="cheakEab026Stub.js"></script>
function cheakEab026(aaz001,aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/singleinsured/CheakEab026Action.do?method=cheakEab026',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

