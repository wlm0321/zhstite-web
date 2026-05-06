//ODA Generated JavaScript Stub for NewPeople2VS.java.judgePeopleWait
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="judgePeopleWaitStub.js"></script>
function judgePeopleWait(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/singleinsuredwait/JudgePeopleWaitAction.do?method=judgePeopleWait',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

