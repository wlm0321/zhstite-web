//ODA Generated JavaScript Stub for SuburbiaInsureRegVS.java.checkOldReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOldRegStub.js"></script>
function checkOldReg(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/suburbiainsurereg/CheckOldRegAction.do?method=checkOldReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

