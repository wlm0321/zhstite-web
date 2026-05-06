//ODA Generated JavaScript Stub for JubaoSingleFundCalcVS.java.getdangci
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getdangciStub.js"></script>
function getdangci(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaosinglefundcalc/GetdangciAction.do?method=getdangci',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

