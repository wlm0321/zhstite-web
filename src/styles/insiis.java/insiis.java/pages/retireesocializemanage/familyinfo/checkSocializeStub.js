//ODA Generated JavaScript Stub for FamilyInfoVS.java.checkSocialize
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkSocializeStub.js"></script>
function checkSocialize(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/familyinfo/CheckSocializeAction.do?method=checkSocialize',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

