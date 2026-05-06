//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getInsureInfofrist
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureInfofristStub.js"></script>
function getInsureInfofrist(aac001,aae140,aae030,aae031,aac008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  ODA_TRANSMIT_OBJECT.aac008 = aac008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetInsureInfofristAction.do?method=getInsureInfofrist',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

