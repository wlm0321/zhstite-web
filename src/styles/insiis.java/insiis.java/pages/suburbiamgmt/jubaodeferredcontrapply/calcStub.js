//ODA Generated JavaScript Stub for JuBaoDeferredcontrApplyVS.java.calc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcStub.js"></script>
function calc(aac001,aaz159,grid1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.grid1 = grid1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaodeferredcontrapply/CalcAction.do?method=calc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

