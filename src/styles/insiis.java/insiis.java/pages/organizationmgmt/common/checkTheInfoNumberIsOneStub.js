//ODA Generated JavaScript Stub for InsureRegVS.java.checkTheInfoNumberIsOne
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTheInfoNumberIsOneStub.js"></script>
function checkTheInfoNumberIsOne(searchText,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/CheckTheInfoNumberIsOneAction.do?method=checkTheInfoNumberIsOne',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

