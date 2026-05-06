//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.getBuzuBz
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBuzuBzStub.js"></script>
function getBuzuBz(bzlx,bzcs,aae031,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.bzlx = bzlx;
  ODA_TRANSMIT_OBJECT.bzcs = bzcs;
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/GetBuzuBzAction.do?method=getBuzuBz',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

