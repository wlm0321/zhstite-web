//ODA Generated JavaScript Stub for InsuresynthesizeTownsVS.java.checkAc39Ad10
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAc39Ad10Stub.js"></script>
function checkAc39Ad10(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/CheckAc39Ad10Action.do?method=checkAc39Ad10',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

