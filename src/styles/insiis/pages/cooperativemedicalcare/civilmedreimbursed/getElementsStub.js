//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.getElements
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getElementsStub.js"></script>
function getElements(aaa100,aaa105,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa100 = aaa100;
  ODA_TRANSMIT_OBJECT.aaa105 = aaa105;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/GetElementsAction.do?method=getElements',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

