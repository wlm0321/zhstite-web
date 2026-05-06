//ODA Generated JavaScript Stub for ArchiveAlterVS.java.checkAab030IsPaternityOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAab030IsPaternityOrNotStub.js"></script>
function checkAab030IsPaternityOrNot(aaz001,aab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/CheckAab030IsPaternityOrNotAction.do?method=checkAab030IsPaternityOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

