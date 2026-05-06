//ODA Generated JavaScript Stub for AddtoInsuredVS.java.DoCounts
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="DoCountsStub.js"></script>
function DoCounts(eac001,aab001,biaoji,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.biaoji = biaoji;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/foxaction/DoCountsAction.do?method=DoCounts',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

