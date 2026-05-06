//ODA Generated JavaScript Stub for MedicineCatalogMgmtVS.java.findAcountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAcountInfoStub.js"></script>
function findAcountInfo(ake001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ake001 = ake001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicinecatalogmgmt/FindAcountInfoAction.do?method=findAcountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

