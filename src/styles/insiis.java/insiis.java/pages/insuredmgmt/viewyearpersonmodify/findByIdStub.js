//ODA Generated JavaScript Stub for ViewYearPersonModifyVS.java.findById
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findByIdStub.js"></script>
function findById(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/viewyearpersonmodify/FindByIdAction.do?method=findById',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

