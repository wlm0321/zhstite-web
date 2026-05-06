//ODA Generated JavaScript Stub for InsureRegVS.java.findEac066two
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findEac066twoStub.js"></script>
function findEac066two(aac012,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac012 = aac012;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/FindEac066twoAction.do?method=findEac066two',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

