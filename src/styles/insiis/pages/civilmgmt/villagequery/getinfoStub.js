//ODA Generated JavaScript Stub for VillageQueryVS.java.getinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getinfoStub.js"></script>
function getinfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
 
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/villagequery/GetinfoAction.do?method=getinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

