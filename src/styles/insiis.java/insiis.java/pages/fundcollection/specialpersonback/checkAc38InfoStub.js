//ODA Generated JavaScript Stub for SpecialPersonBackVS.java.checkAc38Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAc38InfoStub.js"></script>
function checkAc38Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/specialpersonback/CheckAc38InfoAction.do?method=checkAc38Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

