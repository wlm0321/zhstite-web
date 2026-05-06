//ODA Generated JavaScript Stub for UnemploymentRegVS.java.shuxingDao
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="shuxingDaoStub.js"></script>
function shuxingDao(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg/ShuxingDaoAction.do?method=shuxingDao',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

